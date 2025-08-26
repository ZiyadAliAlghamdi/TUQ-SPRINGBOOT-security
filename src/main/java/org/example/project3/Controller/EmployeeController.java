package org.example.project3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiResponse;
import org.example.project3.DTO.UserEmployeeDTO;
import org.example.project3.Model.User;
import org.example.project3.Service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor

public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllEmployees(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/get/{employeeId}")
    public ResponseEntity<?> getSingleEmployee(@PathVariable Integer employeeId){
        return ResponseEntity.ok(employeeService.getSingleEmployee(employeeId));
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerEmployee(@Valid @RequestBody UserEmployeeDTO userEmployeeDTO){
        employeeService.registerEmployee(userEmployeeDTO);
        return ResponseEntity.ok(new ApiResponse("employee added successfully"));
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateEmployee(@AuthenticationPrincipal User user, @Valid @RequestBody UserEmployeeDTO userEmployeeDTO){
        employeeService.updateEmployee(user.getId(),userEmployeeDTO);
        return ResponseEntity.ok(new ApiResponse("employee updated successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteEmployee(@AuthenticationPrincipal User user){
        employeeService.deleteEmployee(user.getId());
        return ResponseEntity.ok(new ApiResponse("employee deleted successfully"));
    }
}
