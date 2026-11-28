
package com.klef.ms.sdp.service;

import java.util.List;



import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.ApplicationClient;
import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.entity.Profile;
import com.klef.ms.sdp.repository.ProfileRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final ApplicationClient applicationClient;
    private final PasswordEncoder passwordEncoder;
   

    @Override
    public Profile addProfile(Profile profile) {
        profile.setPassword(
            passwordEncoder.encode(profile.getPassword())
        );
        return profileRepository.save(profile);
    }

    @Override
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    @Override
    public Profile getProfileById(Long id) {
        return profileRepository.findById(id).orElse(null);
    }

    @Override
    public Profile updateProfile(Long id, Profile profile) {

        Profile existingProfile =
            profileRepository.findById(id).orElse(null);

        if (existingProfile != null) {
            existingProfile.setName(profile.getName());
            existingProfile.setEmail(profile.getEmail());
            existingProfile.setPhone(profile.getPhone());
            existingProfile.setRole(profile.getRole());
            existingProfile.setSkills(profile.getSkills());
            existingProfile.setEducation(profile.getEducation());
            existingProfile.setResumeUrl(profile.getResumeUrl());
            existingProfile.setLinkedinUrl(profile.getLinkedinUrl());
            existingProfile.setGithubUrl(profile.getGithubUrl());

            if (profile.getPassword() != null
                    && !profile.getPassword().isBlank()) {
                existingProfile.setPassword(
                    passwordEncoder.encode(profile.getPassword())
                );
            }

            return profileRepository.save(existingProfile);
        }

        return null;
    }

    @Override
    public void deleteProfile(Long id) {
        profileRepository.deleteById(id);
    }

    @Override
    @CircuitBreaker(
        name = "ApplicationService",
        fallbackMethod = "applicationServiceFallback"
    )
    public ApplicationResponse getApplicationById(Long id) {

        ApplicationResponse application =
                applicationClient.getApplicationById(id);

        System.out.println("Application data received successfully:");
        System.out.println(application);

        return application;
    }

    public ApplicationResponse applicationServiceFallback(
            Long id, Throwable throwable) {

        System.out.println("================================");
        System.out.println("Application Service is unavailable!");
        System.out.println("Circuit Breaker Fallback executed.");
        System.out.println("================================");

        return null;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Profile profile = profileRepository.findByEmail(username)
            .orElseThrow(() ->
                new UsernameNotFoundException(
                    "Profile not found with email: " + username
                )
            );

        return User.builder()
            .username(profile.getEmail())
            .password(profile.getPassword())
            .authorities(
                new SimpleGrantedAuthority(
                    "ROLE_" + profile.getRole().name()
                )
            )
            .build();
    }
}
