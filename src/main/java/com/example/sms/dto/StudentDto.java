package com.example.sms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class StudentDto {
    private Long studentId;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    private String phoneNumber;

    private String course;

    private Integer year;

    @Size(min = 3, max = 20, message = "Username must be 3-20 characters")
    private String username;

    @Size(min = 6, max = 40, message = "Password must be 6-40 characters")
    private String password;
}
