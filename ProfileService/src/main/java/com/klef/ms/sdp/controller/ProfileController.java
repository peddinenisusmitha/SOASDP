package com.klef.ms.sdp.controller;

import java.util.List;
import com.klef.ms.sdp.dto.ProfileResponse;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.LoginResponse;
import com.klef.ms.sdp.dto.ProfileRequest;
import com.klef.ms.sdp.entity.Profile;
import com.klef.ms.sdp.entity.Role;
import com.klef.ms.sdp.security.JwtUtil;
import com.klef.ms.sdp.service.ProfileService;

@RestController
@Validated
@RequestMapping("/profile")
@io.swagger.v3.oas.annotations.security.SecurityRequirement(
        name = "bearerAuth"
)
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Home
    // Public endpoint
    @GetMapping("/")
    public String home() {
        return "Profile Service Project";
    }

    
    @GetMapping("/test")
    public String test() {
        return "Test API Call";
    }

    // Add Profile
    


    // Add Profile
    // Public for registration

    @PostMapping("/add")
    public ResponseEntity<ProfileResponse> addProfile(
            @RequestBody ProfileRequest request) {

        Profile profile = new Profile();

        profile.setName(request.getName());
        profile.setEmail(request.getEmail());
        profile.setPassword(request.getPassword());
        profile.setPhone(request.getPhone());
        profile.setRole(Role.valueOf(request.getRole()));
        profile.setSkills(request.getSkills());
        profile.setEducation(request.getEducation());
        profile.setResumeUrl(request.getResumeUrl());
        profile.setLinkedinUrl(request.getLinkedinUrl());
        profile.setGithubUrl(request.getGithubUrl());

        // Role mapping depends on your Profile entity's Role type

        Profile savedProfile = profileService.addProfile(profile);

        ProfileResponse response = ProfileResponse.builder()
                .name(savedProfile.getName())
                .email(savedProfile.getEmail())
                .phone(savedProfile.getPhone())
                .role(savedProfile.getRole().name())
                .skills(savedProfile.getSkills())
                .education(savedProfile.getEducation())
                .resumeUrl(savedProfile.getResumeUrl())
                .linkedinUrl(savedProfile.getLinkedinUrl())
                .githubUrl(savedProfile.getGithubUrl())
                .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    // Login
    // Public endpoint
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest loginRequest) {

        try {

            UserDetails userDetails =
                    profileService.loadUserByUsername(
                            loginRequest.getEmail()
                    );

            if (!passwordEncoder.matches(
                    loginRequest.getPassword(),
                    userDetails.getPassword())) {

                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body("Invalid email or password");
            }

            String token =
                    jwtUtil.generateToken(userDetails);

            String role =
                    userDetails.getAuthorities()
                            .iterator()
                            .next()
                            .getAuthority();

            return ResponseEntity.ok(
                    new LoginResponse(
                            token,
                            userDetails.getUsername(),
                            role
                    )
            );

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid email or password");
        }
    }

    // Get All Profiles
    // ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
    public ResponseEntity<List<Profile>> getAllProfiles() {

        return ResponseEntity.ok(
                profileService.getAllProfiles()
        );
    }

    // Get Profile By ID
    // ADMIN, CANDIDATE, RECRUITER
    @PreAuthorize("hasAnyRole('ADMIN','CANDIDATE','RECRUITER')")
    @GetMapping("/{id}")
    public ResponseEntity<Profile> getProfileById(
            @PathVariable Long id) {

        Profile profile =
                profileService.getProfileById(id);

        if (profile == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(profile);
    }

    // Update Profile By ID
    // ADMIN, CANDIDATE, RECRUITER
    @PreAuthorize("hasAnyRole('ADMIN','CANDIDATE','RECRUITER')")
    @PutMapping("/update/{id}")
    public ResponseEntity<ProfileResponse> updateProfile(
            @PathVariable Long id,
            @RequestBody ProfileRequest request) {

        Profile profile = new Profile();

        profile.setName(request.getName());
        profile.setEmail(request.getEmail());
        profile.setPassword(request.getPassword());
        profile.setPhone(request.getPhone());
        profile.setRole(Role.valueOf(request.getRole()));
        profile.setSkills(request.getSkills());
        profile.setEducation(request.getEducation());
        profile.setResumeUrl(request.getResumeUrl());
        profile.setLinkedinUrl(request.getLinkedinUrl());
        profile.setGithubUrl(request.getGithubUrl());

        Profile updatedProfile = profileService.updateProfile(id, profile);

        if (updatedProfile == null) {
            return ResponseEntity.notFound().build();
        }

        ProfileResponse response = ProfileResponse.builder()
                .name(updatedProfile.getName())
                .email(updatedProfile.getEmail())
                .phone(updatedProfile.getPhone())
                .role(updatedProfile.getRole().name())
                .skills(updatedProfile.getSkills())
                .education(updatedProfile.getEducation())
                .resumeUrl(updatedProfile.getResumeUrl())
                .linkedinUrl(updatedProfile.getLinkedinUrl())
                .githubUrl(updatedProfile.getGithubUrl())
                .build();

        return ResponseEntity.ok(response);
    }

    // Delete Profile By ID
    // ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProfile(
            @PathVariable Long id) {

        Profile profile =
                profileService.getProfileById(id);

        if (profile == null) {
            return ResponseEntity.notFound().build();
        }

        profileService.deleteProfile(id);

        return ResponseEntity.ok(
                "Profile deleted successfully."
        );
    }

    // Get Application By ID
    // ADMIN, CANDIDATE, RECRUITER
    @PreAuthorize("hasAnyRole('ADMIN','CANDIDATE','RECRUITER')")
    @GetMapping("/application/{id}")
    public ResponseEntity<ApplicationResponse> getApplicationById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                profileService.getApplicationById(id)
        );
    }
}