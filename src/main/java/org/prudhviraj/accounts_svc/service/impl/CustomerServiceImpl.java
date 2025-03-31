package org.prudhviraj.accounts_svc.service.impl;

import lombok.AllArgsConstructor;
import org.prudhviraj.accounts_svc.dto.AccountsDto;
import org.prudhviraj.accounts_svc.dto.CardsDto;
import org.prudhviraj.accounts_svc.dto.CustomerDetailsDto;
import org.prudhviraj.accounts_svc.dto.LoansDto;
import org.prudhviraj.accounts_svc.entity.Accounts;
import org.prudhviraj.accounts_svc.entity.Customer;
import org.prudhviraj.accounts_svc.exceptions.ResourceNotFoundException;
import org.prudhviraj.accounts_svc.mapper.AccountsMapper;
import org.prudhviraj.accounts_svc.mapper.CustomerMapper;
import org.prudhviraj.accounts_svc.repository.AccountsRepository;
import org.prudhviraj.accounts_svc.repository.CustomerRepository;
import org.prudhviraj.accounts_svc.service.ICustomerService;
import org.prudhviraj.accounts_svc.service.client.CardsFeignClient;
import org.prudhviraj.accounts_svc.service.client.LoansFeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements ICustomerService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;
    private CardsFeignClient cardsFeignClient;
    private LoansFeignClient loansFeignClient;


    /**
     * This interface provides methods to fetch customer details.
     *
     * @param mobileNumber - Mobile Number of the Customer
     * @return CustomerDetailsDto
     */
    @Override
    public CustomerDetailsDto fetchCustomerDetails(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Customer", "Mobile Number", mobileNumber)
        );
        Accounts accounts = accountsRepository.findByCustomerId((customer.getCustomerId())).orElseThrow(
                () -> new ResourceNotFoundException("Account", "Customer Id", customer.getCustomerId().toString())
        );

        CustomerDetailsDto customerDetailsDto = CustomerMapper.mapToCustomerDetailsDto(customer,new CustomerDetailsDto());
        customerDetailsDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts,new AccountsDto()));

        ResponseEntity<LoansDto> loanDetails= loansFeignClient.fetchLoanDetails(mobileNumber);
        customerDetailsDto.setLoansDto(loanDetails.getBody());

        ResponseEntity<CardsDto> cardDetails = cardsFeignClient.fetchCardDetails(mobileNumber);
        customerDetailsDto.setCardsDto(cardDetails.getBody());

        return customerDetailsDto;
    }
}
