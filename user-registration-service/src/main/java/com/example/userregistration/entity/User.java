package com.example.userregistration.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @Column(name="first_name")
    private String firstName;
    @Column(name="last_name")
    private String lastName;
    @Column(name="mobile_num", nullable = false, unique = true)
    @NotBlank(message = "Mobile Number is required")
    @Pattern(regexp = "\\d{10}", message = "Mobile number must be of 10 digits")
    private String mobileNum;
    @Column(nullable = false, unique = true)
    @Email(message = "Email must be valid")
     private  String email;
    @Column(nullable = false)
    private String userPassword;

}
