package org.example.project3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiResponse;
import org.example.project3.DTO.DepositWithdrawDTO;
import org.example.project3.DTO.TransferDTO;
import org.example.project3.Model.Account;
import org.example.project3.Model.User;
import org.example.project3.Service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @GetMapping("/details/{accountId}")
    public ResponseEntity<?> getAccountDetails(@AuthenticationPrincipal User user, @PathVariable Integer accountId) {
        return ResponseEntity.ok(accountService.viewAccountDetails(user.getId(), accountId));
    }

    @GetMapping("/my-accounts")
    public ResponseEntity<?> getMyAccounts(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(accountService.listUserAccounts(user.getId()));
    }

    @PostMapping("/create")
    public ResponseEntity<?> createAccount(@AuthenticationPrincipal User user, @Valid @RequestBody Account account) {
        accountService.createAccount(user.getId(), account);
        return ResponseEntity.ok(new ApiResponse("Account created successfully"));
    }

    @PutMapping("/update/{accountId}")
    public ResponseEntity<?> updateAccount(@AuthenticationPrincipal User user, @PathVariable Integer accountId, @Valid @RequestBody Account account) {
        accountService.updateAccount(user.getId(), accountId, account);
        return ResponseEntity.ok(new ApiResponse("Account updated successfully"));
    }

    @DeleteMapping("/delete/{accountId}")
    public ResponseEntity<?> deleteAccount(@AuthenticationPrincipal User user, @PathVariable Integer accountId) {
        accountService.deleteAccount(user.getId(), accountId);
        return ResponseEntity.ok(new ApiResponse("Account deleted successfully"));
    }

    @PutMapping("/activate/{accountId}")
    public ResponseEntity<?> activateAccount(@PathVariable Integer accountId) {
        accountService.activateBankAccount(accountId);
        return ResponseEntity.ok(new ApiResponse("Account activated"));
    }

    @PutMapping("/deposit")
    public ResponseEntity<?> deposit(@RequestBody @Valid DepositWithdrawDTO deposit) {
        accountService.deposit(deposit);
        return ResponseEntity.ok(new ApiResponse("Deposit successful"));
    }

    @PutMapping("/withdraw")
    public ResponseEntity<?> withdraw(@AuthenticationPrincipal User user, @RequestBody @Valid DepositWithdrawDTO draw) {
        accountService.withdraw(user.getId(), draw);
        return ResponseEntity.ok(new ApiResponse("Withdrawal successful"));
    }

    @PutMapping("/transfer")
    public ResponseEntity<?> transfer(@AuthenticationPrincipal User user, @RequestBody @Valid TransferDTO transferDTO) {
        accountService.transfer(user.getId(), transferDTO);
        return ResponseEntity.ok(new ApiResponse("Transfer successful"));
    }

    @PutMapping("/block/{accountId}")
    public ResponseEntity<?> blockBankAccount(@PathVariable Integer accountId) {
        accountService.blockBankAccount(accountId);
        return ResponseEntity.ok(new ApiResponse("Account blocked"));
    }
}
