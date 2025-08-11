package org.prudhviraj.accounts_svc.service.client;

import org.prudhviraj.accounts_svc.dto.CardsDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class CardsFeignClientFallback implements CardsFeignClient {
    /*
    when the cards service is down, this method is called instead of thorowing error we can return null or custom response entity
     */
    @Override
    public ResponseEntity<CardsDto> fetchCardDetails(String correlationId, String mobileNumber) {
        return null;
    }
}
