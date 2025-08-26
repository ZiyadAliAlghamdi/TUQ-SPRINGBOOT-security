package org.example.project3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiResponse;
import org.example.project3.DTO.UserCustomerDTO;
import org.example.project3.Model.User;
import org.example.project3.Service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor

public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCustomers(){
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/get/{customerId}")
    public ResponseEntity<?> getSingleCustomer(@PathVariable Integer customerId){
        return ResponseEntity.ok(customerService.getSingleCustomer(customerId));
    }

    @GetMapping("/get/my-account")
    public ResponseEntity<?> getMyAccount(@AuthenticationPrincipal User user){
        return ResponseEntity.ok(customerService.getSingleCustomer(user.getId()));
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerCustomer(@Valid @RequestBody UserCustomerDTO userCustomerDTO){
        customerService.registerCustomer(userCustomerDTO);
        return ResponseEntity.ok(new ApiResponse("customer added successfully"));
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateCustomer(@AuthenticationPrincipal User user, @Valid @RequestBody UserCustomerDTO userCustomerDTO){
        customerService.updateCustomer(user.getId(),userCustomerDTO);
        return ResponseEntity.ok(new ApiResponse("customer updated successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteCustomer(@AuthenticationPrincipal User user){
        customerService.deleteCustomer(user.getId());
        return ResponseEntity.ok(new ApiResponse("customer deleted successfully"));
    }

    @GetMapping("/accounts")
    public ResponseEntity<?> getAccountsByUser(@AuthenticationPrincipal User user){
        return ResponseEntity.ok(customerService.getAccountsByUser(user.getId()));
    }
}
