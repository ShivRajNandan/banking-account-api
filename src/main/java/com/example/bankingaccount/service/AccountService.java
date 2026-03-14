package com.example.bankingaccount.service;

import com.example.bankingaccount.entity.Account;
import com.example.bankingaccount.dto.TransferRequest;

import java.util.List;

public interface AccountService {

    Account createAccount(Account account);

    Account getAccount(Long id);

    List<Account> getAllAccounts();

    Account deposit(Long id, double amount);

    void transfer(TransferRequest request);
}