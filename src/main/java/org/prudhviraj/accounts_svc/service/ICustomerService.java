package org.prudhviraj.accounts_svc.service;

import org.prudhviraj.accounts_svc.dto.CustomerDetailsDto;

public interface ICustomerService {
    /**
     * This interface provides methods to fetch customer details.
     *
     * @param mobileNumber - Mobile Number of the Customer
     * @return CustomerDetailsDto
     */
    CustomerDetailsDto fetchCustomerDetails(String mobileNumber, String correlationId);
}
