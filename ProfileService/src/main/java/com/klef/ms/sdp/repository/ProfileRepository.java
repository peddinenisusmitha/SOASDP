package com.klef.ms.sdp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.ms.sdp.entity.Profile;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {

    Optional<Profile> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<Profile> findByPhone(String phone);

    boolean existsByPhone(String phone);

    Optional<Profile> findByName(String name);

    Optional<Profile> findByLinkedinUrl(String linkedinUrl);

    Optional<Profile> findByGithubUrl(String githubUrl);
}