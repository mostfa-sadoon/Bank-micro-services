package com.eazybytes.accounts.service.Impl;

import com.eazybytes.accounts.constats.AccountConstants;
import com.eazybytes.accounts.dto.AccountDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.entity.Accounts;
import com.eazybytes.accounts.entity.Customer;
import com.eazybytes.accounts.exception.CustomerAlreadyExistException;
import com.eazybytes.accounts.exception.ResourceNotFoundException;
import com.eazybytes.accounts.mapper.AccountMapper;
import com.eazybytes.accounts.mapper.CustomerMapper;
import com.eazybytes.accounts.repository.AccountsRepository;
import com.eazybytes.accounts.repository.CustomerRepository;
import com.eazybytes.accounts.service.AccountServiceInterface;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountService implements AccountServiceInterface {

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    AccountsRepository accountsRepository;

    @Override
    public void CreateAccount(CustomerDto dto) {
        System.out.println("sto"+dto);
        Customer entity = CustomerMapper.mapToCustomer(dto);
        System.out.println("entity is"+entity);
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(dto.getMobileNumber());
        if(optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistException("cusomer already registerd with given mobile number"+ dto.getMobileNumber());
        }
        // entity.setCreatedAt(LocalDateTime.now());
        // entity.setCreatedBy("Anonymous");
        Customer savedCustomer = customerRepository.save(entity);
        accountsRepository.save(createAccount(savedCustomer));
    }

    private Accounts createAccount(Customer customer){
        Accounts Account = new Accounts();
        Account.setCustomerId(customer.getCustomerId());
//        Long randomAccountNumber = 10000000L +new Random().nextInt(90000000);
//
//        Account.setAccountNumber(randomAccountNumber);
        Account.setAccountType(AccountConstants.SAVINGS);
        Account.setBranchAddress(AccountConstants.ADDRESS);
        Account.setCreatedBy("Anonymous");
        Account.setCreatedAt(LocalDateTime.now());
        return Account;
    }


    public boolean updateAccount(CustomerDto dto){
        boolean isUpdated = false;
        AccountDto accountDto = dto.getAccount();
        if(accountDto != null){
             Accounts account = accountsRepository.findById(accountDto.getAccountNumber()).orElseThrow(
                     ()->new ResourceNotFoundException("Account","AccountNumber",accountDto.getAccountNumber().toString())
             );
             Accounts accountEntity = AccountMapper.mapToAccounts(accountDto);
             accountsRepository.save(accountEntity);

            Customer customer = customerRepository.findById(dto.getCustomerId()).orElseThrow(
                    ()->new ResourceNotFoundException("customer","CustomerId",dto.getCustomerId().toString())
            );
            Customer customerEntity = CustomerMapper.mapToCustomer(dto);
            customerRepository.save(customerEntity);
            isUpdated = true;
        }
        return isUpdated;
    }


    public CustomerDto fetchAccount(String mobileNumber){
        Customer customer =  customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("customer","mobile_number",mobileNumber)
        );

        Accounts account =  accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                ()-> new ResourceNotFoundException("account","customer id", customer.getCustomerId().toString())
        );

        return CustomerMapper.mapToCustomerDto(customer);
    }


    public  boolean deleteAccount(String mobileNumber){
        Customer customer =  customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("customer","mobile_number",mobileNumber)
        );
        customerRepository.deleteById(customer.getCustomerId());
        accountsRepository.deleteByCustomerId(customer.getCustomerId());

        return true;
    }
}
