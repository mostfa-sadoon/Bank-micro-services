package com.eazybytes.accounts.entity;


import jakarta.persistence.*;
import lombok.*;

@Builder
@Setter @Getter @ToString @AllArgsConstructor @NoArgsConstructor
@Entity
public class Customer extends BaseEntity{

    @Column(name="customer_id")
    @GeneratedValue(strategy = GenerationType.AUTO,generator = "native")
    @Id
    private  Long customerId;


    private String name;
    private String email;
    @Column(name = "mobile_number")
    private String mobileNumber;
}
