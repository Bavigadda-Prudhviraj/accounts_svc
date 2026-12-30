package org.prudhviraj.accounts_svc;

import org.prudhviraj.accounts_svc.repository.CustomerRepository;
import org.prudhviraj.accounts_svc.service.client.CardsFeignClient;
import org.prudhviraj.accounts_svc.service.client.LoansFeignClient;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * Uses the database and the cards and loans clients once while the service starts.
 * The first use of each is slow, and without this the first customer request can exceed
 * the gateway's 4 second limit, or be returned without its card or loan.
 */
@Component
public class WarmUp implements ApplicationRunner {

    private final CustomerRepository customerRepository;
    private final CardsFeignClient cardsFeignClient;
    private final LoansFeignClient loansFeignClient;

    public WarmUp(CustomerRepository customerRepository, CardsFeignClient cardsFeignClient, LoansFeignClient loansFeignClient) {
        this.customerRepository = customerRepository;
        this.cardsFeignClient = cardsFeignClient;
        this.loansFeignClient = loansFeignClient;
    }

    @Override
    public void run(ApplicationArguments args) {
        customerRepository.findByMobileNumber("0");
        // "0" matches no customer. The fallbacks handle the error, also when a service is not up yet.
        cardsFeignClient.fetchCardDetails("warm-up", "0");
        loansFeignClient.fetchLoanDetails("warm-up", "0");
    }
}
