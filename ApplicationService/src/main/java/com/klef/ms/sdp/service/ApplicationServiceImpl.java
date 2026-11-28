
package com.klef.ms.sdp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.JobClient;
import com.klef.ms.sdp.client.ProfileClient;

import com.klef.ms.sdp.dto.ApplicationRequest;
import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.dto.JobResponse;
import com.klef.ms.sdp.dto.ProfileResponse;

import com.klef.ms.sdp.entity.Application;

import com.klef.ms.sdp.exception.ResourceNotFoundException;

import com.klef.ms.sdp.repository.ApplicationRepository;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private JobClient jobClient;

    @Autowired
    private ProfileClient profileClient;


    // ADD APPLICATION
    @Override
    public ApplicationResponse addApplication(ApplicationRequest request) {

        JobResponse job;

        try {
            job = jobClient.getJobById(request.getJobId());

        } catch (Exception e) {
            e.printStackTrace();

            throw new RuntimeException(
                "Failed to fetch job from Job Service for ID: "
                + request.getJobId()
                + ". Actual error: "
                + e.getMessage()
            );
        }

        if (job == null) {
            throw new ResourceNotFoundException(
                "Job not found with id: " + request.getJobId()
            );
        }

        Application application = Application.builder()
                .candidateId(request.getCandidateId())
                .jobId(request.getJobId())
                .build();

        Application savedApplication =
                applicationRepository.save(application);

        return ApplicationResponse.builder()
                .applicationId(savedApplication.getApplicationId())
                .candidateId(savedApplication.getCandidateId())
                .jobId(savedApplication.getJobId())
                .applicationDate(savedApplication.getApplicationDate())
                .build();
    }


    // GET APPLICATION BY ID
    @Override
    public ApplicationResponse getApplicationById(Long id) {

        Application application =
                applicationRepository.findById(id).orElse(null);

        if (application == null) {
            throw new ResourceNotFoundException(
                "Application not found with id: " + id
            );
        }

        return ApplicationResponse.builder()
                .applicationId(application.getApplicationId())
                .candidateId(application.getCandidateId())
                .jobId(application.getJobId())
                .applicationDate(application.getApplicationDate())
                .build();
    }


    // UPDATE APPLICATION
    @Override
    public ApplicationResponse updateApplication(
            Long id, ApplicationRequest request) {

        Application application =
                applicationRepository.findById(id).orElse(null);

        if (application == null) {
            throw new ResourceNotFoundException(
                "Application not found with id: " + id
            );
        }

        application.setCandidateId(request.getCandidateId());
        application.setJobId(request.getJobId());

        Application updatedApplication =
                applicationRepository.save(application);

        return ApplicationResponse.builder()
                .applicationId(updatedApplication.getApplicationId())
                .candidateId(updatedApplication.getCandidateId())
                .jobId(updatedApplication.getJobId())
                .applicationDate(updatedApplication.getApplicationDate())
                .build();
    }


    // DELETE APPLICATION
    @Override
    public void deleteApplicationById(Long id) {

        Application application =
                applicationRepository.findById(id).orElse(null);

        if (application == null) {
            throw new ResourceNotFoundException(
                "Application not found with id: " + id
            );
        }

        applicationRepository.delete(application);
    }


    // GET ALL APPLICATIONS
    @Override
    public List<ApplicationResponse> getAllApplications() {

        List<Application> applications =
                applicationRepository.findAll();

        List<ApplicationResponse> responses = new ArrayList<>();

        for (Application application : applications) {

            ApplicationResponse response =
                    ApplicationResponse.builder()
                            .applicationId(application.getApplicationId())
                            .candidateId(application.getCandidateId())
                            .jobId(application.getJobId())
                            .applicationDate(application.getApplicationDate())
                            .build();

            responses.add(response);
        }

        return responses;
    }


    // GET APPLICATIONS BY JOB ID
    @Override
    public List<ApplicationResponse> getApplicationsByJobId(Long jobId) {

        List<Application> applications =
                applicationRepository.findByJobId(jobId);

        List<ApplicationResponse> responseList = new ArrayList<>();

        for (Application application : applications) {

            ApplicationResponse response =
                    ApplicationResponse.builder()
                            .applicationId(application.getApplicationId())
                            .candidateId(application.getCandidateId())
                            .jobId(application.getJobId())
                            .applicationDate(application.getApplicationDate())
                            .build();

            responseList.add(response);
        }

        return responseList;
    }


    // SERVICE-TO-SERVICE COMMUNICATION WITH PROFILE SERVICE
    @Override
    public ProfileResponse getProfileById(Long id) {

        ProfileResponse profile =
                profileClient.getProfileById(id);

        if (profile == null) {
            throw new ResourceNotFoundException(
                "Profile not found with id: " + id
            );
        }

        return profile;
    }

}
