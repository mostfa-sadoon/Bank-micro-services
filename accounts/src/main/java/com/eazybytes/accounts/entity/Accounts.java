package com.eazybytes.accounts.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Accounts extends BaseEntity{

    @Column(name="customer_id")
    private  Long customerId;

    @Column(name="account_number")
    @GeneratedValue(strategy = GenerationType.AUTO,generator = "native")
    @Id
    private  Long accountNumber;


    @Column(name="account_type")
    private  String accountType;
    @Column(name="account_address")
    private  String branchAddress;
}
