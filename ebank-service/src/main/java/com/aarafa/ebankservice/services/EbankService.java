package com.aarafa.ebankservice.services;


import com.aarafa.ebankservice.entites.BankAccount;
import com.aarafa.ebankservice.feign.CustomerRestClient;
import com.aarafa.ebankservice.model.Customer;
import com.aarafa.ebankservice.repository.BankAccountRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class EbankService {

    private BankAccountRepository accountRepository;
    private CustomerRestClient customerRestClient;

    public EbankService(BankAccountRepository bankAccountRepository, CustomerRestClient customerRestClient) {
        this.accountRepository = bankAccountRepository;
        this.customerRestClient = customerRestClient;
    }

    @McpTool(description = "Get All Bank Accounts")
    public List<BankAccount> getAllBankAccounts() {
       return accountRepository.findAll();
    }

    @McpTool(description = "Get Bank Account By ID")
    public BankAccount getBankAccountById(@McpToolParam(description = "The Bank account id") String id) {
        BankAccount account = accountRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Account not found"));
        Customer customer = customerRestClient.getCustomerById(account.getCustomerId());
        account.setCustomer(customer);
        return account;
    }

    @McpTool(description = "Save a new bank Account")
    public BankAccount save(@McpToolParam(description = "The bank account to save(balance, type, customerId)") BankAccount bankAccount) {
        try {
            Customer customer = customerRestClient.getCustomerById(bankAccount.getCustomerId());
            bankAccount.setId(UUID.randomUUID().toString());
            bankAccount.setCreatedAt(new Date());
            return accountRepository.save(bankAccount);
        } catch (Exception exp) {
            throw new RuntimeException(exp.getMessage());
        }
    }

}
