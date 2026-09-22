package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.entity.Profile;
import com.klef.ms.sdp.service.ProfileService;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    // Home
    @GetMapping("/")
    public String home() {
        return "Profile Service Project";
    }

    // Add Profile
    @PostMapping("/add")
    public ResponseEntity<Profile> addProfile(@RequestBody Profile profile) {
        return ResponseEntity.ok(profileService.addProfile(profile));
    }

    // Get All Profiles
    @GetMapping("/all")
    public ResponseEntity<List<Profile>> getAllProfiles() {
        return ResponseEntity.ok(profileService.getAllProfiles());
    }

    // Get Profile By ID
    @GetMapping("/{id}")
    public ResponseEntity<Profile> getProfileById(@PathVariable Long id) {

        Profile profile = profileService.getProfileById(id);

        if (profile == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(profile);
    }

    // Update Profile By ID
    @PutMapping("/update/{id}")
    public ResponseEntity<Profile> updateProfile(
            @PathVariable Long id,
            @RequestBody Profile profile) {

        Profile updatedProfile = profileService.updateProfile(id, profile);

        if (updatedProfile == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProfile);
    }

    // Delete Profile By ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProfile(@PathVariable Long id) {

        Profile profile = profileService.getProfileById(id);

        if (profile == null) {
            return ResponseEntity.notFound().build();
        }

        profileService.deleteProfile(id);

        return ResponseEntity.ok("Profile deleted successfully");
    }
    @GetMapping("/application/{id}")
    public ResponseEntity<ApplicationResponse> getApplicationById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                profileService.getApplicationById(id)
        );
    }
}