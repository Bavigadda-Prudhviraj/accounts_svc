package org.prudhviraj.accounts_svc.service.client;

import org.prudhviraj.accounts_svc.dto.LoansDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class LoansFeignClientFallback implements LoansFeignClient {
    /*
    when the loan service is down, this fallback method will be called instead of throwing an exception, we can send a dummy/custom response
     */
    @Override
    public ResponseEntity<LoansDto> fetchLoanDetails(String correlationId, String mobileNumber) {
        return null;
    }
}
