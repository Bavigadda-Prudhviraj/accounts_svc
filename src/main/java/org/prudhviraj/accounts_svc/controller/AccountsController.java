package org.prudhviraj.accounts_svc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.prudhviraj.accounts_svc.constants.AccountsConstants;
import org.prudhviraj.accounts_svc.dto.*;
import org.prudhviraj.accounts_svc.service.impl.AccountsServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Account Management API",
        description = "APIs for managing customer accounts, including creation, retrieval, update, and deletion"
)
@RestController
@AllArgsConstructor
@Validated
@RequestMapping(path = "/api/v1/accounts", produces = MediaType.APPLICATION_JSON_VALUE)
public class AccountsController {
    private AccountsServiceImpl accountsServiceImpl;

    @PostMapping(path = "/create")
    @Operation(
            summary = "Create a new customer account",
            description = "Registers a new customer and creates an associated account."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {
        accountsServiceImpl.createAccount(customerDto);
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(new ResponseDto(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201));
    }

    @GetMapping(path = "/fetch")
    @Operation(
            summary = "Retrieve customer account details",
            description = "Fetches account details based on the customer's registered mobile number."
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
    public ResponseEntity<CustomerAccountsDto> fetchAccountDetails(@RequestParam @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid mobile number. It should be 10 digits and start with 6, 7, 8, or 9.") String mobileNumber) {
        CustomerAccountsDto customerAccountsDto = accountsServiceImpl.fetchAccount(mobileNumber);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerAccountsDto);
    }

    @PutMapping(path = "/update")
    @Operation(
            summary = "Update an existing customer account",
            description = "Modifies the details of an existing customer account based on the provided information."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Customer account details successfully updated."
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error occurred while updating account."
            )
    })
    public ResponseEntity<ResponseDto> updateAccount(@Valid @RequestBody CustomerAccountsDto customerAccountsDto) {
        boolean isUpdated = accountsServiceImpl.updateAccount(customerAccountsDto);
        if(isUpdated){
            return ResponseEntity.
                    status(HttpStatus.OK).
                    body(new ResponseDto(AccountsConstants.STATUS_200, AccountsConstants.MESSAGE_200));
        }else {
            return ResponseEntity.
                    status(HttpStatus.EXPECTATION_FAILED).
                    body(new ResponseDto(AccountsConstants.STATUS_417, AccountsConstants.MESSAGE_417_UPDATE));
        }
    }

    @DeleteMapping(path = "/delete")
    @Operation(
            summary = "Delete a customer account",
            description = "Removes an existing customer account from the system based on the provided mobile number."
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
    public ResponseEntity<ResponseDto> deleteAccount(@RequestParam String mobileNumber) {
        boolean isDeleted = accountsServiceImpl.deleteAccount(mobileNumber);
        if(isDeleted){
            return ResponseEntity.
                    status(HttpStatus.OK).
                    body(new ResponseDto(AccountsConstants.STATUS_200, AccountsConstants.MESSAGE_200));
        }else {
            return ResponseEntity.
                    status(HttpStatus.EXPECTATION_FAILED).
                    body(new ResponseDto(AccountsConstants.STATUS_417, AccountsConstants.MESSAGE_417_DELETE));
        }
    }
}
