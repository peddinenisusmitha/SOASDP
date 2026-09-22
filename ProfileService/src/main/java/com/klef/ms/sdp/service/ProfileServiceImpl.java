package com.klef.ms.sdp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.ApplicationClient;
import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.entity.Profile;
import com.klef.ms.sdp.repository.ProfileRepository;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;

    private final ApplicationClient applicationClient;

    public ProfileServiceImpl(
            ProfileRepository profileRepository,
            ApplicationClient applicationClient) {

        this.profileRepository = profileRepository;
        this.applicationClient = applicationClient;
    }

        @Override
    public Profile addProfile(Profile profile) {
        return profileRepository.save(profile);
    }

    // GET ALL PROFILES
    @Override
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    
    @Override
    public Profile getProfileById(Long id) {
        return profileRepository.findById(id).orElse(null);
    }

    // UPDATE BY ID
    @Override
    public Profile updateProfile(Long id, Profile profile) {

        Profile existingProfile =
                profileRepository.findById(id).orElse(null);

        if (existingProfile != null) {

            existingProfile.setName(profile.getName());
            existingProfile.setEmail(profile.getEmail());
            existingProfile.setPassword(profile.getPassword());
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

    // DELETE BY ID
    @Override
    public void deleteProfile(Long id) {
        profileRepository.deleteById(id);
    }

    
    @Override
    public ApplicationResponse getApplicationById(Long id) {

        return applicationClient.getApplicationById(id);
    }
}