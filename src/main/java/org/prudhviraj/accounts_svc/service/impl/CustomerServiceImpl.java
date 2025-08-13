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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements ICustomerService {

    private final AccountsRepository accountsRepository;
    private final CustomerRepository customerRepository;
    private final CardsFeignClient cardsFeignClient;
    private final LoansFeignClient loansFeignClient;

    public CustomerServiceImpl(AccountsRepository accountsRepository, CustomerRepository customerRepository, CardsFeignClient cardsFeignClient, LoansFeignClient loansFeignClient) {
        this.accountsRepository = accountsRepository;
        this.customerRepository = customerRepository;
        this.cardsFeignClient = cardsFeignClient;
        this.loansFeignClient = loansFeignClient;
    }

    private final Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);


    /**
     * This interface provides methods to fetch customer details.
     *
     * @param mobileNumber - Mobile Number of the Customer
     * @return CustomerDetailsDto
     */
    @Override
    public CustomerDetailsDto fetchCustomerDetails(String mobileNumber, String correlationId) {
        logger.info("Fetching customer details for MobileNumber: {}, CorrelationId: {}", mobileNumber, correlationId);

        logger.debug("Attempting to find customer with mobile number: {}", mobileNumber);
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> {
                    logger.error("Customer not found with mobile number: {}", mobileNumber);
                    return new ResourceNotFoundException("Customer", "Mobile Number", mobileNumber);
                }
        );
        logger.info("Customer fetched successfully with ID: {}", customer.getCustomerId());

        logger.debug("Fetching account for customer ID: {}", customer.getCustomerId());
        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> {
                    logger.error("Account not found for customer ID: {}", customer.getCustomerId());
                    return new ResourceNotFoundException("Account", "Customer Id", customer.getCustomerId().toString());
                }
        );
        logger.info("Account fetched successfully for Customer ID: {}", customer.getCustomerId());

        CustomerDetailsDto customerDetailsDto = CustomerMapper.mapToCustomerDetailsDto(customer, new CustomerDetailsDto());
        customerDetailsDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts, new AccountsDto()));
        logger.debug("Mapped customer and account details to DTO");

        logger.debug("Calling Loans service for MobileNumber: {}", mobileNumber);
        ResponseEntity<LoansDto> loanDetails = loansFeignClient.fetchLoanDetails(correlationId, mobileNumber);
        if (loanDetails != null) {
            customerDetailsDto.setLoansDto(loanDetails.getBody());
        }
        logger.info("Loan details fetched successfully");

        logger.debug("Calling Cards service for MobileNumber: {}", mobileNumber);
        ResponseEntity<CardsDto> cardDetails = cardsFeignClient.fetchCardDetails(correlationId, mobileNumber);
        if (cardDetails != null) {
            customerDetailsDto.setCardsDto(cardDetails.getBody());
        }
        logger.info("Card details fetched successfully");

        logger.info("Successfully assembled CustomerDetailsDto for MobileNumber: {}", mobileNumber);
        return customerDetailsDto;
    }

}
