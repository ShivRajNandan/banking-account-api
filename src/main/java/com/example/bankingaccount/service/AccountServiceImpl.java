package com.example.bankingaccount.service;

import com.example.bankingaccount.entity.Account;
import com.example.bankingaccount.repository.AccountRepository;
import com.example.bankingaccount.dto.TransferRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;

    public AccountServiceImpl(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public Account createAccount(Account account) {
        return repository.save(account);
    }

    @Override
    public Account getAccount(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Override
    public List<Account> getAllAccounts() {
        return repository.findAll();
    }

    @Override
    public Account deposit(Long id, double amount) {
        Account account = getAccount(id);
        account.setBalance(account.getBalance() + amount);
        return repository.save(account);
    }

    @Transactional
    @Override
    public void transfer(TransferRequest request) {

        Account from = getAccount(request.getFromAccountId());
        Account to = getAccount(request.getToAccountId());

        if (from.getBalance() < request.getAmount()) {
            throw new RuntimeException("Insufficient balance");
        }

        from.setBalance(from.getBalance() - request.getAmount());
        to.setBalance(to.getBalance() + request.getAmount());

        repository.save(from);
        repository.save(to);
    }
}