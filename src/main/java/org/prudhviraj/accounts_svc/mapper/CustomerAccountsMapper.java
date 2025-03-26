package org.prudhviraj.accounts_svc.mapper;

import org.prudhviraj.accounts_svc.dto.AccountsDto;
import org.prudhviraj.accounts_svc.dto.CustomerAccountsDto;
import org.prudhviraj.accounts_svc.dto.CustomerDto;
import org.prudhviraj.accounts_svc.entity.Accounts;

public class CustomerAccountsMapper {
    public static CustomerAccountsDto mapToCustomerAccountsMapper(CustomerDto customerDto, AccountsDto accountsDto) {
        CustomerAccountsDto customerAccountsDto = new CustomerAccountsDto();
        customerAccountsDto.setName(customerDto.getName());
        customerAccountsDto.setEmail(customerDto.getEmail());
        customerAccountsDto.setMobileNumber(customerDto.getMobileNumber());
        customerAccountsDto.setAccountNumber(accountsDto.getAccountNumber());
        customerAccountsDto.setAccountType(accountsDto.getAccountType());
        customerAccountsDto.setBranchAddress(accountsDto.getBranchAddress());
        return customerAccountsDto;

    }
    public static CustomerDto mapToCustomerDto(CustomerAccountsDto customerAccountsDto, CustomerDto customerDto) {
        customerDto.setName(customerAccountsDto.getName());
        customerDto.setEmail(customerAccountsDto.getEmail());
        customerDto.setMobileNumber(customerAccountsDto.getMobileNumber());
        return customerDto;
    }
    public static AccountsDto mapToAccountsDto(CustomerAccountsDto customerAccountsDto, AccountsDto accountsDto) {
        //accountsDto.setAccountNumber(customerAccountsDto.getAccountNumber());
        accountsDto.setAccountType(customerAccountsDto.getAccountType());
        accountsDto.setBranchAddress(customerAccountsDto.getBranchAddress());
        return accountsDto;
    }

}
