package org.prudhviraj.accounts_svc.controller;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.prudhviraj.accounts_svc.constants.AccountsConstants;
import org.prudhviraj.accounts_svc.dto.*;
import org.prudhviraj.accounts_svc.service.IAccountsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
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
@Validated
@RequestMapping(path = "/api/v1/accounts", produces = MediaType.APPLICATION_JSON_VALUE)
public class AccountsController {
    private final IAccountsService iAccountsService;

    public AccountsController(IAccountsService iAccountsService) {
        this.iAccountsService = iAccountsService;
    }

    @Value("${build.version:unknown}")
    private String buildVersion;

    @Autowired
    private Environment environment;

    @Autowired
    private  AccountsContactInfoDto accountsContactInfoDto;

    private static final Logger log = LoggerFactory.getLogger(AccountsController.class);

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
        iAccountsService.createAccount(customerDto);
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
        CustomerAccountsDto customerAccountsDto = iAccountsService.fetchAccount(mobileNumber);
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
        boolean isUpdated = iAccountsService.updateAccount(customerAccountsDto);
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
        boolean isDeleted = iAccountsService.deleteAccount(mobileNumber);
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

    @Operation(
            summary = "Get the build version of the application",
            description = "Returns the build version of the application as a string."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @Retry(name = "getBuildVersion", fallbackMethod = "getBuildVersionFallback")
    @GetMapping(path = "/build-info")
    public ResponseEntity<String> getBuildVersion() {
        log.info("getBuildVersion() method is invoked");

        // Throwing an exception here will trigger Resilience4j's retry mechanism.
        // If the thrown exception type is listed in 'ignoreExceptions' in application.yml,
        // retries will be skipped and the fallback method will be called immediately.
        // Example for testing ignoreExceptions:
        // throw new NullPointerException("Testing ignoreExceptions");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(buildVersion);
    }

    // Fallback method for getBuildVersion
    // the method signature should be same as the original method signature
    // we have to add one extra parameter in the method signature Throwable
    public ResponseEntity<String> getBuildVersionFallback(Throwable throwable) {
        log.info("getBuildVersionFallback() method is invoked");
        log.error("Fallback called due to: {}", throwable.getClass().getName(), throwable);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("dummy build version");
    }

    @Operation(
            summary = "Get the java version of the application",
            description = "Returns the java version of the application as a string."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @RateLimiter(name = "getJavaVersion",fallbackMethod = "getJavaVersionFallback")
    @GetMapping(path = "/java-info")
    public ResponseEntity<String> getJavaVersion() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(environment.getProperty("JAVA_HOME"));
    }
    public ResponseEntity<String> getJavaVersionFallback(Throwable throwable) {
        log.info("getJavaVersionFallback() method is invoked");
        log.error("Fallback called due to: {}", throwable.getClass().getName(), throwable);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("dummy java version");
    }
    @Operation(
            summary = "Get the maven version of the application",
            description = "Returns the maven version of the application as a string."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
    )})
    @GetMapping(path = "/maven-info")
    public ResponseEntity<String> getMavenVersion() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(environment.getProperty("MAVEN_HOME"));
    }

    @Operation(
            summary = "Get the contact information of the application",
            description = "Returns the contact information of the application."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @GetMapping(path = "/contact-info")
    public ResponseEntity<AccountsContactInfoDto> getContactInfo() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accountsContactInfoDto);
    }
}
