package com.example.Employee.Detail.Controlller;


import com.example.Employee.Detail.Service.EmployeeService;
import com.example.Employee.Detail.Model.Employee;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @GetMapping("/h")
    String h() {
        return "h";
    }


    @PostMapping("/createnewuser")
    String create(@RequestBody Employee employee){
         employeeService.create(employee);
         return "user with ID -"+employee.getId()+" is created successfully";
    }

    @ApiResponses(value={
            @ApiResponse(responseCode = "200" ,description="success in fetching user data"),
            @ApiResponse(responseCode = "404" ,description="failed to fetch user not found")
    })
    @GetMapping("/finduserbyid/{id}")
    ResponseEntity<Employee> getuserbyid(@PathVariable Long id){
        try{
            Employee employee=employeeService.getuserbyid(id);
            return new ResponseEntity<>(employee,HttpStatus.OK);
    }
        catch(RuntimeException e){
        return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/findingalluser")
    ResponseEntity<List<Employee>> getAlluser(){
        return new ResponseEntity<List<Employee>>(employeeService.getAlluser(),HttpStatus.OK);
    }


    @ApiResponses(value={
            @ApiResponse(responseCode = "200" ,description="success in updating user data"),
            @ApiResponse(responseCode = "404" ,description=" user not found to update ")
    })
    @PutMapping("/updatinguserbyid/{id}")
    ResponseEntity<Employee> updatebyid(@PathVariable Long id,@RequestBody Employee employee){
        try {
            Employee employee1 = employeeService.updatebyid(id, employee);
            return new ResponseEntity<>(employee1,HttpStatus.OK);
        }
        catch(RuntimeException e){
            return new  ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
    }


    //new
    @ApiResponses(value={
            @ApiResponse(responseCode = "200" ,description="successfully deleted the user"),
            @ApiResponse(responseCode = "404" ,description=" user not found to delete")
    })
    @DeleteMapping("/deleteuserbyid/{id}")
    ResponseEntity<Employee> deleteuserbyid(@PathVariable Long id){
        try {
            Employee emp=employeeService.deleteuserbyid(id);
            return new ResponseEntity<>(emp, HttpStatus.OK);
        }
        catch(RuntimeException e){
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
    }




}
