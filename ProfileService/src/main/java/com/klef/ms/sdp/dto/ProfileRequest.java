package com.klef.ms.sdp.dto;

import jakarta.validation.constraints.Email;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProfileRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @NotBlank(message = "Phone is required")
    private String phone;

    @NotBlank(message = "Role is required")
    private String role;

    @NotBlank(message = "Skills are required")
    private String skills;

    @NotBlank(message = "Education is required")
    private String education;

    private String resumeUrl;

    private String linkedinUrl;

    private String githubUrl;
}