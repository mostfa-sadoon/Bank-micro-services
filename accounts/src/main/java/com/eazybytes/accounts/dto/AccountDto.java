package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema( name = "account", description = "schema to hold account info")
@Data
@AllArgsConstructor @NoArgsConstructor @Builder
public class AccountDto {
    @NotEmpty(message="account number shouldn't be null or empty")
    private  Long   accountNumber;
    @NotEmpty(message="account type shouldn't be null or empty")
    private  String accountType;
    @NotEmpty(message="branch Address type shouldn't be null or empty")
    private  String branchAddress;
}
