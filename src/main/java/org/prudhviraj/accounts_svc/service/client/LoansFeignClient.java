package org.prudhviraj.accounts_svc.service.client;


import org.prudhviraj.accounts_svc.dto.LoansDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

//@FeignClient(name = "loans", url = "http://loans-svc:8090") //this is for docker compose setup
@FeignClient(name = "loans", fallback = LoansFeignClientFallback.class) //(name = "loans", url = "http://localhost:8090") this is for local setup
public interface LoansFeignClient {
    @GetMapping("/api/v1/loans/fetch")
    public ResponseEntity<LoansDto> fetchLoanDetails(@RequestHeader("saveMoneyBank-correlation-id") String correlationId, @RequestParam String mobileNumber);

}
