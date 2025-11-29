package com.eazybytes.accounts.mapper;

import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.entity.Customer;

public class CustomerMapper {

    public  static CustomerDto mapToCustomerDto(Customer entity){
        return CustomerDto.builder()
                .email(entity.getEmail())
                .mobileNumber(entity.getMobileNumber())
                .name(entity.getName())
                .build();

    }

    public  static Customer mapToCustomer(CustomerDto dto){
        return Customer.builder()
                .email(dto.getEmail())
                .mobileNumber(dto.getMobileNumber())
                .name(dto.getName())
                .build();
    }


}
