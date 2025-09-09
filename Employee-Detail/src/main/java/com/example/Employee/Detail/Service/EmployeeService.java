package com.example.Employee.Detail.Service;


import com.example.Employee.Detail.Model.Employee;
import com.example.Employee.Detail.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository employeeRepository;

    public Employee create(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee getuserbyid(Long id) {
      return   employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee id not found"));
    }

    public List<Employee> getAlluser() {
        return employeeRepository.findAll();
    }

    public Employee update(Employee employee) {
        return employeeRepository.save(employee);
    }


//normal if user not found create  , if found update that user detail
//    public Employee updatebyid(Long id,Employee employee) {
//    return   employeeRepository.findById(id).map( existingemployee-> {
//                employee.setId(id);
//                return employeeRepository.save(employee);
//            }).orElseThrow(()->new RuntimeException("user not found"));
//    }


    //modified if id not found for update
    public Employee updatebyid(Long id,Employee employee) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if(optionalEmployee.isEmpty())    {
            throw new RuntimeException("not found id to update");
        }
        employee.setId(id);
        return employeeRepository.save(employee);
    }


    public Employee deleteuserbyid(Long id) {
       Optional<Employee> emp= employeeRepository.findById(id);
       if(emp.isEmpty())    {
           throw new RuntimeException("employee id not found");
       }
       else{
           Employee del_emp=emp.get();
           employeeRepository.delete(del_emp);
           return del_emp;
       }

    }
}
