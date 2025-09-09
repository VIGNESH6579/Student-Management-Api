package com.example.Employee.Detail.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue
    Long id;
    String name;
    @Email
    String email;
}
