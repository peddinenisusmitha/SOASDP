package com.klef.ms.sdp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfileResponse {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private String role;

    private String skills;

    private String education;

    private String resumeUrl;

    private String linkedinUrl;

    private String githubUrl;
}