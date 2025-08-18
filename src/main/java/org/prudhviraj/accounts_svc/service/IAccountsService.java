package org.prudhviraj.accounts_svc.service;

import org.prudhviraj.accounts_svc.dto.CustomerAccountsDto;
import org.prudhviraj.accounts_svc.dto.CustomerDto;
import org.springframework.stereotype.Service;

import java.util.Optional;


public interface IAccountsService {
    /**
     * Create a new account.
     * @param customerDto the customer details
     */
    void createAccount(CustomerDto customerDto);
    CustomerAccountsDto fetchAccount(String mobileNumber);
    boolean updateAccount(CustomerAccountsDto customerAccountsDto);
    boolean deleteAccount(String mobileNumber);
    boolean updateCommunicationStatus(Long accountNumber);
}
