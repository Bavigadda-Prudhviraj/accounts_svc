package org.prudhviraj.accounts_svc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Schema(
    name = "CustomerDetails",
    description = "Schema to hold Customer, Account, Card and Loan details"
)
@Data
public class CustomerDetailsDto {
    @Schema(
            description = "Name of the customer",
            example = "Bavigadda Prudhviraj"
    )
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @Schema(
            description = "Email of the customer",
            example = "prudhviraj729@gmail.com"
    )
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Schema(
            description = "10-digit mobile number of the customer, starting with 6, 7, 8, or 9",
            example = "6302610681"
    )
    @NotBlank(message = "Mobile number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Invalid mobile number. It should be 10 digits and start with 6, 7, 8, or 9."
    )
    private String mobileNumber;

    @Schema(
            description = "Account details of the customer"
    )
    private AccountsDto accountsDto;
    @Schema(
            description = "Card details of the customer"
    )
    private CardsDto cardsDto;
    @Schema(
            description = "Loan details of the customer"
    )
    private LoansDto loansDto;
}
