package org.prudhviraj.accounts_svc.service.impl;

import lombok.AllArgsConstructor;
import org.prudhviraj.accounts_svc.constants.AccountsConstants;
import org.prudhviraj.accounts_svc.dto.AccountsDto;
import org.prudhviraj.accounts_svc.dto.AccountsMsgDto;
import org.prudhviraj.accounts_svc.dto.CustomerAccountsDto;
import org.prudhviraj.accounts_svc.dto.CustomerDto;
import org.prudhviraj.accounts_svc.entity.Accounts;
import org.prudhviraj.accounts_svc.entity.Customer;
import org.prudhviraj.accounts_svc.exceptions.CustomerAlreadyExistsException;
import org.prudhviraj.accounts_svc.exceptions.ResourceNotFoundException;
import org.prudhviraj.accounts_svc.mapper.AccountsMapper;
import org.prudhviraj.accounts_svc.mapper.CustomerAccountsMapper;
import org.prudhviraj.accounts_svc.mapper.CustomerMapper;
import org.prudhviraj.accounts_svc.repository.AccountsRepository;
import org.prudhviraj.accounts_svc.repository.CustomerRepository;
import org.prudhviraj.accounts_svc.service.IAccountsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.function.ServerResponse;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {
    private static final Logger log = LoggerFactory.getLogger(AccountsServiceImpl.class);
    /**
    Spring 4.3+ Improvement,If a class has only one constructor, Spring automatically injects dependencies,
    so there's no need to explicitly use @Autowired.
     */
    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;
    private final StreamBridge streamBridge;

    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto, new Customer());
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customer.getMobileNumber());
        if (optionalCustomer.isPresent()) {
            throw new CustomerAlreadyExistsException("Customer already exists");
        }
        Customer savedCustomer = customerRepository.save(customer);
        Accounts savedAccount  = accountsRepository.save(createNewAccount(savedCustomer));
        sendCommunication(savedAccount, savedCustomer);
    }
    private void sendCommunication(Accounts account, Customer customer) {
        var accountsMsgDto = new AccountsMsgDto(account.getAccountNumber(), customer.getName(),
                customer.getEmail(),"+91" + customer.getMobileNumber());
        log.info("Sending Communication request for the details: {}", accountsMsgDto);
        var result = streamBridge.send("sendCommunication-out-0", accountsMsgDto);
        log.info("Is the Communication request successfully triggered ? : {}", result);
    }

    @Override
    public boolean updateCommunicationStatus(Long accountNumber) {
        boolean isUpdated = false;
        if(accountNumber !=null ){
            Accounts accounts = accountsRepository.findById(accountNumber).orElseThrow(
                    () -> new ResourceNotFoundException("Account", "AccountNumber", accountNumber.toString())
            );
            accounts.setCommunicationSw(true);
            accountsRepository.save(accounts);
            isUpdated = true;
        }
        return  isUpdated;
    }



    private Accounts createNewAccount(Customer customer) {
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);
        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);

        return newAccount;
    }

    @Override
    public CustomerAccountsDto fetchAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Customer", "Mobile Number", mobileNumber)
        );
        Accounts accounts = accountsRepository.findByCustomerId((customer.getCustomerId())).orElseThrow(
                () -> new ResourceNotFoundException("Account", "Customer Id", customer.getCustomerId().toString())
        );
        return CustomerAccountsMapper.mapToCustomerAccountsMapper(CustomerMapper.mapToCustomerDto(customer, new CustomerDto()), AccountsMapper.mapToAccountsDto(accounts, new AccountsDto()));
    }

    /**
     * @param customerAccountsDto
     * @return
     */
    @Override
    public boolean updateAccount(CustomerAccountsDto customerAccountsDto) {
        boolean isUpdated = false;
        Accounts accounts = accountsRepository.findByAccountNumber(customerAccountsDto.getAccountNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "Account Number", customerAccountsDto.getAccountNumber().toString())
        );
        if (accounts != null) {
            AccountsDto updatedAccountDto = CustomerAccountsMapper.mapToAccountsDto(customerAccountsDto, AccountsMapper.mapToAccountsDto(accounts, new AccountsDto()));
            Accounts updatedAccount = AccountsMapper.mapToAccounts(updatedAccountDto, accounts);
            accountsRepository.save(updatedAccount);
            Customer customer = customerRepository.findByCustomerId(accounts.getCustomerId()).orElseThrow(
                    () -> new ResourceNotFoundException("Customer", "Customer Id", accounts.getCustomerId().toString())
            );
            CustomerDto updatedCustomerDto = CustomerAccountsMapper.mapToCustomerDto(customerAccountsDto, CustomerMapper.mapToCustomerDto(customer, new CustomerDto()));
            Customer updatedCustomer = CustomerMapper.mapToCustomer(updatedCustomerDto, customer);
            customerRepository.save(updatedCustomer);
            isUpdated = true;

        }

        return isUpdated;
    }

    /**
     * @param mobileNumber
     * @return
     */
    @Override
    public boolean deleteAccount(String mobileNumber) {
        // Retrieve customer by mobile number (throws exception if not found)
        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "Mobile Number", mobileNumber));

        // Retrieve account by customer ID (throws exception if not found)
        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Account", "Customer Id", customer.getCustomerId().toString()));

        // Delete account and customer
        accountsRepository.deleteByCustomerId(accounts.getCustomerId());
        customerRepository.deleteById(accounts.getCustomerId());

        return true;
    }





}
