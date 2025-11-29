package com.eazybytes.accounts.mapper;

import com.eazybytes.accounts.dto.AccountDto;
import com.eazybytes.accounts.entity.Accounts;

public class AccountMapper {

    public static AccountDto mapToAccountDto(Accounts entity){
        return AccountDto.builder()
                .accountNumber(entity.getAccountNumber())
                .accountType(entity.getAccountType())
                .branchAddress(entity.getBranchAddress())
                .build();
    }

    public static Accounts mapToAccounts(AccountDto dto){
        return Accounts.builder()
                .accountNumber(dto.getAccountNumber())
                .branchAddress(dto.getBranchAddress())
                .accountType(dto.getAccountType())
                .build();
    }


}
