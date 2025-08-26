package org.example.project3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiException;
import org.example.project3.DTO.UserCustomerDTO;
import org.example.project3.Model.Account;
import org.example.project3.Model.Customer;
import org.example.project3.Model.User;
import org.example.project3.Repository.AccountRepository;
import org.example.project3.Repository.CustomerRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    
    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    public Customer getSingleCustomer(Integer customerId){
        return customerRepository.findById(customerId)
                .orElseThrow(()-> new ApiException("customer not found"));
    }


    public void registerCustomer(UserCustomerDTO userCustomerDTO){

        User user = new User();

        user.setUsername(userCustomerDTO.getUsername());
        user.setPassword(bCryptPasswordEncoder.encode(userCustomerDTO.getPassword()));
        user.setName(userCustomerDTO.getName());
        user.setEmail(userCustomerDTO.getEmail());
        user.setRole("CUSTOMER");
        
        
        Customer customer = new Customer();
        
        customer.setPhoneNumber(userCustomerDTO.getPhoneNumber());
        customer.setUser(user);
        customerRepository.save(customer);
    }

    public void updateCustomer(Integer customerId, UserCustomerDTO userCustomerDTO){
        Customer oldCustomer = customerRepository.findById(customerId)
                .orElseThrow(()-> new ApiException("customer not found"));


        User user = oldCustomer.getUser();

        user.setUsername(userCustomerDTO.getUsername());
        user.setPassword(bCryptPasswordEncoder.encode(userCustomerDTO.getPassword()));
        user.setName(userCustomerDTO.getName());
        user.setEmail(userCustomerDTO.getEmail());
        user.setRole("CUSTOMER");


        oldCustomer.setPhoneNumber(userCustomerDTO.getPhoneNumber());
        customerRepository.save(oldCustomer);
    }

    public void deleteCustomer(Integer customerId){
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(()-> new ApiException("customer not found"));

        customerRepository.delete(customer);
    }

    public List<Account> getAccountsByUser(Integer userId){
        Customer customer = customerRepository.findById(userId)
                .orElseThrow(()->new ApiException("customer not found"));

        return accountRepository.findAllByCustomer(customer);
    }
}
