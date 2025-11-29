package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
@Schema(name = "customer", description = "schema to hold customer and account info")
@Data @AllArgsConstructor @Builder
public class CustomerDto {
    private Long   customerId;

    @Schema(name = "customer name",example = "Mostafa Saadoun")
    @NotEmpty(message="name can't be empty or null")
    @Size(min = 5 , max = 30, message = "the length of name of customer should be between 5 and 30 chatacter")
    private String name;
    @NotEmpty(message="email can't be empty or null")
    @Email(message = "email address should be valied mail")
    private String email;
    @Pattern(regexp = "^[09][0-9]{10}$")
    private String mobileNumber;
    private AccountDto Account;
}
