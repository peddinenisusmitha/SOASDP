
package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.ApplicationRequest;
import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.dto.ProfileResponse;
import com.klef.ms.sdp.service.ApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/application")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/")
    public String home()
    {
        return "welcome to Application Service.";
    }

    @PostMapping("/add")
    public ApplicationResponse addApplication(
            @Valid @RequestBody ApplicationRequest request)
    {
        return applicationService.addApplication(request);
    }

    @GetMapping("/displayall")
    public List<ApplicationResponse> displayAllApplications()
    {
        return applicationService.getAllApplications();
    }

    @GetMapping("/display/{id}")
    public ApplicationResponse displayById(@PathVariable Long id)
    {
        return applicationService.getApplicationById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteApplication(@PathVariable Long id) {

        applicationService.deleteApplicationById(id);

        return "Application deleted successfully";
    }

    @PutMapping("/update/{id}")
    public ApplicationResponse updateApplication(
            @PathVariable Long id,
            @Valid @RequestBody ApplicationRequest request)
    {
        return applicationService.updateApplication(id, request);
    }

    @GetMapping("/job/{jobId}")
    public List<ApplicationResponse> getApplicationsByJobId(
            @PathVariable Long jobId) {

        return applicationService.getApplicationsByJobId(jobId);
    }

    // SERVICE-TO-SERVICE COMMUNICATION WITH PROFILE SERVICE
    @GetMapping("/profile/{id}")
    public ProfileResponse getProfileById(@PathVariable Long id) {

        return applicationService.getProfileById(id);
    }
}
