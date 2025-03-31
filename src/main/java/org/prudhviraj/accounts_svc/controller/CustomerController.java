package org.prudhviraj.accounts_svc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

import org.prudhviraj.accounts_svc.dto.CustomerDetailsDto;
import org.prudhviraj.accounts_svc.dto.ErrorResponseDto;
import org.prudhviraj.accounts_svc.service.ICustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(
        name = "REST Api fot Customer Management in Save Money Bank.",
        description = "REST Api in Save Money Bank to FETCH Customer Details.")
@RestController
@Validated
@RequestMapping(path = "/api/v1/customers", produces = MediaType.APPLICATION_JSON_VALUE)
public class CustomerController {

    private final ICustomerService iCustomerService;

    public CustomerController(ICustomerService  iCustomerService){
        this.iCustomerService = iCustomerService;
    }

    @Operation(
            summary = "Fetch Customer Details",
            description = "Fetch Customer Details from Save Money Bank."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Expectation Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping(path = "/fetchCustomerDetails")
    public ResponseEntity<CustomerDetailsDto> fetchCustomerDetails(@Valid @RequestParam
                                                                   @Pattern(regexp = "^[6-9]\\d{9}$",
                                                                           message = "Invalid mobile number. It should be 10 digits and start with 6, 7, 8, or 9.")
                                                                   String mobileNumber)  {
       CustomerDetailsDto customerDetailsDto = iCustomerService.fetchCustomerDetails(mobileNumber);
       return ResponseEntity.status(HttpStatus.OK).body(customerDetailsDto);
    }
}

