package org.prudhviraj.accounts_svc.service.client;

import org.prudhviraj.accounts_svc.dto.CardsDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

//@FeignClient(name = "cards", url = "http://cards-svc:9000") // For Docker
@FeignClient(name = "cards", fallback = CardsFeignClientFallback.class) //(name = "cards", url = "http://localhost:9000") For Local setup
public interface CardsFeignClient {
    @GetMapping(value = "/api/v1/cards/fetch", consumes = "application/json")
    public ResponseEntity<CardsDto> fetchCardDetails(@RequestHeader("saveMoneyBank-correlation-id") String correlationId, @RequestParam String mobileNumber);

}
