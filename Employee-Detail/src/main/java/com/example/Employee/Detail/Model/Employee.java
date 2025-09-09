package com.example.Employee.Detail.Model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Employee {
    @Id
    @GeneratedValue

     Long id;
    String name;
    int age;
    String dept;
    long salary;
    @Schema(name = "description"  ,example="type anything in string")
    String description;

}
