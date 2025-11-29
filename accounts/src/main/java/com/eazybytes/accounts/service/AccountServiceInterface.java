package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDto;

public interface AccountServiceInterface {

    /**
     *
     * @param dto - CustomerDto object
     */

    void CreateAccount(CustomerDto dto);

    /**
     *
     * @param dto - customerDto object
     */
    boolean updateAccount(CustomerDto dto);

    CustomerDto fetchAccount(String mobileNumber);

    /**
     *
     * @param mobileNumber - input mobile number
     * @return boolean id deleted account true or false
     */
    boolean deleteAccount(String mobileNumber);
}
