
package com.klef.ms.sdp.service;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.klef.ms.sdp.dto.ApplicationResponse;

import com.klef.ms.sdp.dto.ProfileRequest;

import com.klef.ms.sdp.entity.Profile;

public interface ProfileService extends UserDetailsService {

    Profile addProfile(Profile profile);

    List<Profile> getAllProfiles();

    Profile getProfileById(Long id);

    Profile updateProfile(Long id, Profile profile);

    void deleteProfile(Long id);

    ApplicationResponse getApplicationById(Long id);
}

