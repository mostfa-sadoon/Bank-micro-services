package com.eazybytes.accounts.controller;


import com.eazybytes.accounts.constats.AccountConstants;
import com.eazybytes.accounts.dto.AccountDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.service.AccountServiceInterface;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
@Tag(
        name="crud Rest Api for Account ib Ezay Bank ",
        description = "Crud for Easy bank used for create update delete fetch"

)
@RestController
@RequestMapping(path = "/api" , produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
public class AccountController {

    private AccountServiceInterface accountServiceInterface;


    @Operation(
            summary = "Created account api",
            description = "Rest Api to create Custoemr and Account in Eazy Bank"
    )
   @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto dto){
       accountServiceInterface.CreateAccount(dto);
       return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(AccountConstants.STATUS_201,AccountConstants.MESSAGE_201));
   }


   @GetMapping("/fetch")
   public ResponseEntity<CustomerDto> fetchAccount(@RequestParam
                                                      @Pattern(regexp = "^[09][0-9]{10}$")
                                                      String mobileNumber){
        CustomerDto customerDto = accountServiceInterface.fetchAccount(mobileNumber);
        return   ResponseEntity.status(HttpStatus.OK).body(customerDto);
   }


   @PostMapping("/update")
    public ResponseEntity<ResponseDto> updateAccount(@Valid @RequestBody CustomerDto dto){
       boolean isUpdated = accountServiceInterface.updateAccount(dto);
       if(isUpdated){
           return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(AccountConstants.STATUS_200 , AccountConstants.MESSAGE_200));
       }else {
           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseDto(AccountConstants.STATUS_500 , AccountConstants.MESSAGE_500));
       }
   }

   @DeleteMapping("/delete")
   public ResponseEntity<ResponseDto> deleteAccount(@RequestParam
                                                       @Pattern(regexp = "^[09][0-9]{10}$")
                                                       String mobileNumber){
        boolean isDeleted = accountServiceInterface.deleteAccount(mobileNumber);
        if(isDeleted){
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(AccountConstants.STATUS_200,AccountConstants.MESSAGE_200));
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseDto(AccountConstants.STATUS_500,AccountConstants.MESSAGE_500));
   }
}
