package org.example.project3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiException;
import org.example.project3.DTO.UserEmployeeDTO;
import org.example.project3.Model.Employee;
import org.example.project3.Model.User;
import org.example.project3.Repository.EmployeeRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    
    private final EmployeeRepository employeeRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getSingleEmployee(Integer employeeId){
        return employeeRepository.findById(employeeId)
                .orElseThrow(()-> new ApiException("employee not found"));
    }


    public void registerEmployee(UserEmployeeDTO userEmployeeDTO){
        User user = new User();

        user.setUsername(userEmployeeDTO.getUsername());
        user.setPassword(bCryptPasswordEncoder.encode(userEmployeeDTO.getPassword()));
        user.setName(userEmployeeDTO.getName());
        user.setEmail(userEmployeeDTO.getEmail());
        user.setRole("EMPLOYEE");

        Employee employee = new Employee();

        employee.setSalary(userEmployeeDTO.getSalary());
        employee.setPosition(userEmployeeDTO.getPosition());
        employee.setUser(user);
        employeeRepository.save(employee);
    }

    public void updateEmployee(Integer employeeId, UserEmployeeDTO userEmployeeDTO){
        Employee oldEmployee = employeeRepository.findById(employeeId)
                .orElseThrow(()-> new ApiException("employee not found"));

        User user = oldEmployee.getUser();

        user.setUsername(userEmployeeDTO.getUsername());
        user.setPassword(bCryptPasswordEncoder.encode(userEmployeeDTO.getPassword()));
        user.setName(userEmployeeDTO.getName());
        user.setEmail(userEmployeeDTO.getEmail());
        user.setRole("EMPLOYEE");

        oldEmployee.setPosition(userEmployeeDTO.getPosition());
        oldEmployee.setSalary(userEmployeeDTO.getSalary());
        employeeRepository.save(oldEmployee);
    }

    public void deleteEmployee(Integer employeeId){
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(()-> new ApiException("employee not found"));

        employeeRepository.delete(employee);
    }
}
