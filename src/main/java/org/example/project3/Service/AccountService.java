package org.example.project3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiException;
import org.example.project3.DTO.DepositWithdrawDTO;
import org.example.project3.DTO.TransferDTO;
import org.example.project3.Model.Account;
import org.example.project3.Model.Customer;
import org.example.project3.Repository.AccountRepository;
import org.example.project3.Repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public List<Account> getAllAccounts(){
        return accountRepository.findAll();
    }

    public Account viewAccountDetails(Integer userId, Integer accountId){
        Account account = accountRepository.findById(accountId)
                .orElseThrow(()-> new ApiException("account not found"));
        if (!account.getCustomer().getId().equals(userId)){
            throw new ApiException("Unauthorized");
        }
        return account;
    }

    public List<Account> listUserAccounts(Integer userId){
        Customer customer = customerRepository.findById(userId)
                .orElseThrow(() -> new ApiException("customer not found"));
        return accountRepository.findAllByCustomer(customer);
    }


    public void createAccount(Integer customerId,Account account){
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ApiException("customer not found"));

        account.setIsActive(false);
        account.setCustomer(customer);

        accountRepository.save(account);
    }

    public void updateAccount(Integer customerId, Integer accountId, Account account){

        Account oldAccount = accountRepository.findById(accountId)
                .orElseThrow(()-> new ApiException("account not found"));

        if (!oldAccount.getCustomer().getId().equals(customerId)){
            throw new ApiException("Unauthorized");
        }

        oldAccount.setBalance(account.getBalance());
        oldAccount.setAccountNumber(account.getAccountNumber());
        oldAccount.setIsActive(account.getIsActive());
        accountRepository.save(oldAccount);
    }

    public void deleteAccount(Integer customerId, Integer accountId){
        Account account = accountRepository.findById(accountId)
                .orElseThrow(()-> new ApiException("account not found"));

        if (!account.getCustomer().getId().equals(customerId)){
            throw new ApiException("Unauthorized");
        }

        accountRepository.delete(account);
    }

    public void activateBankAccount(Integer accountId){
        Account account = accountRepository.findById(accountId)
                .orElseThrow(()-> new ApiException("account not found"));

        if (account.getIsActive()){
            throw new ApiException("account is already activated");
        }

        account.setIsActive(true);
        accountRepository.save(account);
    }


    public void deposit(DepositWithdrawDTO deposit){
        Account account = accountRepository.findById(deposit.getAccountId())
                .orElseThrow(()->new ApiException("account not found"));

        if (!account.getIsActive())
            throw new ApiException("account is blocked");

        if (deposit.getAmount() <= 0)
            throw new ApiException("invalid deposit");

        account.setBalance(account.getBalance()+deposit.getAmount());
        accountRepository.save(account);
    }

    public void withdraw(Integer customerId, DepositWithdrawDTO draw){
        Account account = accountRepository.findById(draw.getAccountId())
                .orElseThrow(()-> new ApiException("account not found"));

        if (!account.getCustomer().getId().equals(customerId)){
            throw new ApiException("Unauthorized");
        }

        if (!account.getIsActive())
            throw new ApiException("account is blocked");

        if (draw.getAmount() <=0 || draw.getAmount() > account.getBalance())
            throw new ApiException("invalid withdraw");

        account.setBalance(account.getBalance()-draw.getAmount());
        accountRepository.save(account);
    }

    public void transfer(Integer customerId, TransferDTO transferDTO){
        Account fromAccount = accountRepository.findById(transferDTO.getFromAccountId())
                .orElseThrow(()-> new ApiException("fromAccount not found"));

        Account toAccount = accountRepository.findById(transferDTO.getToAccountId())
                .orElseThrow(()-> new ApiException("toAccount not found"));

        if (!fromAccount.getCustomer().getId().equals(customerId)){
            throw new ApiException("Unauthorized");
        }

        if (!fromAccount.getIsActive() || !toAccount.getIsActive())
            throw new ApiException("check account availability");


        if (transferDTO.getAmount() <=0 ||transferDTO.getAmount() > fromAccount.getBalance())
            throw new ApiException("invalid transfer");

        fromAccount.setBalance(fromAccount.getBalance()-transferDTO.getAmount());
        toAccount.setBalance(toAccount.getBalance() + transferDTO.getAmount());
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }


    public void blockBankAccount(Integer accountId){
        Account account = accountRepository.findById(accountId)
                .orElseThrow(()-> new ApiException("account not found"));

        if (!account.getIsActive()){
            throw new ApiException("account is already blocked");
        }

        account.setIsActive(false);
        accountRepository.save(account);
    }

}
