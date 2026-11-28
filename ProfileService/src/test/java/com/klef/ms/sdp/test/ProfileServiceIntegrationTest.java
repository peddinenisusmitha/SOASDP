
package com.klef.ms.sdp.test;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class ProfileServiceIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private DiscoveryClient discoveryClient;

    // COMMON METHOD: LOGIN AND GET JWT TOKEN
    private String getJWTToken() throws Exception {

        String loginRequest =
                "{"
                + "\"email\":\"admin@gmail.com\","
                + "\"password\":\"Admin@123\""
                + "}";

        MvcResult result = mockMvc.perform(
                post("/profile/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginRequest))
                .andExpect(status().isOk())
                .andReturn();

        String response =
                result.getResponse().getContentAsString();

        JsonNode jsonNode = objectMapper.readTree(response);
        JsonNode tokenNode = jsonNode.get("token");

        assertNotNull(tokenNode, "JWT token was not generated");

        String token = tokenNode.asText();

        assertFalse(token.isBlank());

        return token;
    }

    // TEST CASE 1: VALID LOGIN AND PROFILE API
    @Test
    void testValidWorkflow() throws Exception {

        String token = getJWTToken();

        MvcResult result = mockMvc.perform(
                get("/profile/all")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andReturn();

        String response =
                result.getResponse().getContentAsString();

        assertNotNull(response);
        assertFalse(response.isBlank());

        System.out.println("TC-1 PASSED: JWT and Profile API");
        System.out.println("Response: " + response);
    }

    // TEST CASE 2: INVALID JWT
    @Test
    void testInvalidJWT() throws Exception {

        mockMvc.perform(
                get("/profile/displayall")
                        .header("Authorization",
                                "Bearer invalid-jwt-token"))
                .andExpect(status().isUnauthorized());

        System.out.println("TC-2 PASSED: Invalid JWT rejected");
    }

    // TEST CASE 3: NO JWT TOKEN
    @Test
    void testNoJWTToken() throws Exception {

        mockMvc.perform(get("/profile/all"))
                .andExpect(status().isUnauthorized());

        System.out.println("TC-3 PASSED: Missing JWT rejected");
    }

    // TEST CASE 4: PROFILE SERVICE DISCOVERY
    @Test
    void testServiceDiscovery() {

        List<ServiceInstance> instances =
                discoveryClient.getInstances("profileservice");

        assertTrue(instances.size() >= 3,
                "ProfileService must be registered in Eureka");

        for (ServiceInstance instance : instances) {
            System.out.println("Service: profileservice");
            System.out.println("Host: " + instance.getHost());
            System.out.println("Port: " + instance.getPort());
            System.out.println("URI: " + instance.getUri());
        }

        System.out.println("TC-4 PASSED: ProfileService discovered");
    }

    // TEST CASE 5: APPLICATION SERVICE DISCOVERY
    @Test
    void testApplicationServiceDiscovery() {

        List<ServiceInstance> instances =
                discoveryClient.getInstances("ApplicationService");

        assertTrue(instances.size() >= 2,
                "ApplicationService must be registered in Eureka");

        System.out.println(
                "ApplicationService instances: " + instances.size());

        for (ServiceInstance instance : instances) {
            System.out.println("URI: " + instance.getUri());
        }

        System.out.println("TC-5 PASSED: ApplicationService discovered");
    }

    // TEST CASE 6: PROFILE HOME API
    @Test
    void testProfileHomeAPI() throws Exception {

        mockMvc.perform(get("/profile/"))
                .andExpect(status().isOk());

        System.out.println("TC-6 PASSED: Profile home API");
    }

    // TEST CASE 7: GET PROFILE BY ID
    @Test
    void testGetProfileById() throws Exception {

        String token = getJWTToken();

        mockMvc.perform(
                get("/profile/1")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());

        System.out.println("TC-7 PASSED: Get profile by ID");
    }

    // TEST CASE 8: PROFILE APPLICATION API
    @Test
    void testProfileApplicationAPI() throws Exception {

        String token = getJWTToken();

        MvcResult result = mockMvc.perform(
                get("/profile/application/1")
                        .header("Authorization", "Bearer " + token))
                .andReturn();

        System.out.println("Application API Status: "
                + result.getResponse().getStatus());

        assertTrue(
                result.getResponse().getStatus() < 500,
                "Application API returned a server error");

        System.out.println("TC-8 COMPLETED: Profile application API");
    }
}
