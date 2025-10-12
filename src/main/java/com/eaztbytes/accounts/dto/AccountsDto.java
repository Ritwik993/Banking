package com.eaztbytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold the account information of the customer"
)
public class AccountsDto {

    @Schema(
            description = "Account number of the customer"
    )
    @NotEmpty(message = "Account number cannot be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})",message = "Account number must be 10 digits")
    private Long accountNumber;

    @Schema(
            description = "Acoount type of the customer",example="Savings"
    )
    @NotEmpty(message = "Account type cannot be empty or null")
    private String accountType;

    @Schema(
            description = "Branch address of the bank"
    )
    @NotEmpty(message = "Branch Address cannot be empty or null")
    private String branchAddress;
}


