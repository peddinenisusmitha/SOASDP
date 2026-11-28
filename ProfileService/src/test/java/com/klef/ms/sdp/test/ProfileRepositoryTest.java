
package com.klef.ms.sdp.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.klef.ms.sdp.entity.Profile;
import com.klef.ms.sdp.entity.Role;
import com.klef.ms.sdp.repository.ProfileRepository;

@SpringBootTest
class ProfileRepositoryTest {

    @Autowired
    private ProfileRepository repository;

    @Test
    void testFindAllProfiles() {
        List<Profile> profiles = repository.findAll();
        assertNotNull(profiles);
        System.out.println("Total Profiles: " + profiles.size());
    }

    @Test
    void testFindProfileById() {
        List<Profile> profiles = repository.findAll();

        assertFalse(profiles.isEmpty());

        Long id = profiles.get(0).getId();
        Optional<Profile> profile = repository.findById(id);

        assertTrue(profile.isPresent());
        assertEquals(id, profile.get().getId());

        System.out.println("Profile ID: " + profile.get().getId());
        System.out.println("Name: " + profile.get().getName());
        System.out.println("Email: " + profile.get().getEmail());
    }

    @Test
    void testFindProfileByEmail() {
        List<Profile> profiles = repository.findAll();

        assertFalse(profiles.isEmpty());

        String email = profiles.get(0).getEmail();
        Optional<Profile> profile = repository.findByEmail(email);
 
        assertTrue(profile.isPresent());
        assertEquals(email, profile.get().getEmail());

        System.out.println("Email: " + profile.get().getEmail());
    }

    @Test
    void testFindProfileByInvalidEmail() {
        Optional<Profile> profile =
                repository.findByEmail("notfound@example.com");

        assertTrue(profile.isEmpty());
    }

    @Test
    void testDatabaseConnection() {
        long count = repository.count();

        assertTrue(count >= 0);
        System.out.println("Total Profiles in Database: " + count);
    }

    @Test
    void testProfileDetails() {
        List<Profile> profiles = repository.findAll();

        assertFalse(profiles.isEmpty());

        Profile profile = profiles.get(0);

        assertNotNull(profile.getId());
        assertNotNull(profile.getName());
        assertNotNull(profile.getEmail());
        assertNotNull(profile.getPassword());
        assertNotNull(profile.getPhone());
        assertNotNull(profile.getRole());

        System.out.println("Name: " + profile.getName());
        System.out.println("Email: " + profile.getEmail());
        System.out.println("Role: " + profile.getRole());
    }

    @Test
    void testProfileRole() {
        List<Profile> profiles = repository.findAll();

        assertFalse(profiles.isEmpty());

        Role role = profiles.get(0).getRole();

        assertNotNull(role);
        assertTrue(
            role == Role.ADMIN ||
            role == Role.CANDIDATE ||
            role == Role.RECRUITER
        );

        System.out.println("Role: " + role.name());
    }

    @Test
    void testTotalProfileCount() {
        long count = repository.count();

        assertTrue(count >= 0);
        System.out.println("Total Profile Count: " + count);
    }

    @Test
    void testProfileEmailExists() {
        List<Profile> profiles = repository.findAll();

        assertFalse(profiles.isEmpty());

        String email = profiles.get(0).getEmail();

        assertTrue(repository.existsByEmail(email));
    }
}