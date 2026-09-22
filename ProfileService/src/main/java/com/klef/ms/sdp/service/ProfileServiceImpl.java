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

@Service
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final ApplicationClient applicationClient;
    private final PasswordEncoder passwordEncoder;

    public ProfileServiceImpl(
            ProfileRepository profileRepository,
            ApplicationClient applicationClient,
            PasswordEncoder passwordEncoder) {

        this.profileRepository = profileRepository;
        this.applicationClient = applicationClient;
        this.passwordEncoder = passwordEncoder;
    }

    // ADD PROFILE

    @Override
    public Profile addProfile(Profile profile) {

        profile.setPassword(
                passwordEncoder.encode(profile.getPassword())
        );

        return profileRepository.save(profile);
    }

    // GET ALL PROFILES

    @Override
    public List<Profile> getAllProfiles() {

        return profileRepository.findAll();
    }

    // GET PROFILE BY ID

    @Override
    public Profile getProfileById(Long id) {

        return profileRepository.findById(id).orElse(null);
    }

    // UPDATE PROFILE BY ID

    @Override
    public Profile updateProfile(Long id, Profile profile) {

        Profile existingProfile =
                profileRepository.findById(id).orElse(null);

        if (existingProfile != null) {

            existingProfile.setName(profile.getName());
            existingProfile.setEmail(profile.getEmail());

            // Encode password when updating
            existingProfile.setPassword(
                    passwordEncoder.encode(profile.getPassword())
            );

            existingProfile.setPhone(profile.getPhone());
            existingProfile.setRole(profile.getRole());
            existingProfile.setSkills(profile.getSkills());
            existingProfile.setEducation(profile.getEducation());
            existingProfile.setResumeUrl(profile.getResumeUrl());
            existingProfile.setLinkedinUrl(profile.getLinkedinUrl());
            existingProfile.setGithubUrl(profile.getGithubUrl());

            return profileRepository.save(existingProfile);
        }

        return null;
    }

    // DELETE PROFILE BY ID

    @Override
    public void deleteProfile(Long id) {

        profileRepository.deleteById(id);
    }

    // PROFILE -> APPLICATION SERVICE

    @Override
    public ApplicationResponse getApplicationById(Long id) {

        return applicationClient.getApplicationById(id);
    }

    // JWT - LOAD USER BY EMAIL

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Profile profile = profileRepository
                .findByEmail(username)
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