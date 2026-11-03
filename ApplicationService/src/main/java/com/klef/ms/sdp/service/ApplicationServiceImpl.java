package com.klef.ms.sdp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.JobClient;
import com.klef.ms.sdp.dto.ApplicationRequest;
import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.dto.JobResponse;
import com.klef.ms.sdp.entity.Application;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.repository.ApplicationRepository;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;
    @Autowired
    private JobClient jobClient;

    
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
    
    @Override
    public ApplicationResponse getApplicationById(Long id) 
    {

        Application application =applicationRepository.findById(id).orElse(null);

        if (application == null) 
        {
            throw new ResourceNotFoundException("Application not found with id : " + id);
        }

        ApplicationResponse response = ApplicationResponse.builder()
                .applicationId(application.getApplicationId())
                .candidateId(application.getCandidateId())
                .jobId(application.getJobId())
                .applicationDate(application.getApplicationDate())
                .build();

        return response;
    }

    @Override
    public ApplicationResponse updateApplication(
            Long id, ApplicationRequest request) 
    {

        Application application =applicationRepository.findById(id).orElse(null);

        if (application == null) 
        {
            throw new ResourceNotFoundException("Application not found with id : " + id);
        }

        application.setCandidateId(request.getCandidateId());
        application.setJobId(request.getJobId());

        Application updatedApplication =
                applicationRepository.save(application);

        ApplicationResponse response = ApplicationResponse.builder()
                .applicationId(updatedApplication.getApplicationId())
                .candidateId(updatedApplication.getCandidateId())
                .jobId(updatedApplication.getJobId())
                .applicationDate(updatedApplication.getApplicationDate())
                .build();

        return response;
    }

    @Override
    public void deleteApplicationById(Long id) 
    {

        Application application =applicationRepository.findById(id).orElse(null);

        if (application == null) 
        {
            throw new ResourceNotFoundException("Application not found with id : " + id);
        }

        applicationRepository.delete(application);
    }

    @Override
    public List<ApplicationResponse> getAllApplications() 
    {

        List<Application> applications =applicationRepository.findAll();

        List<ApplicationResponse> responses =new ArrayList<>();

        for (Application application : applications) 
        {

            ApplicationResponse response =ApplicationResponse.builder()
                            .applicationId(application.getApplicationId())
                            .candidateId(application.getCandidateId())
                            .jobId(application.getJobId())
                            .applicationDate(application.getApplicationDate())
                            .build();

            responses.add(response);
        }

        return responses;
    }

    @Override
    public List<ApplicationResponse> getApplicationsByJobId(Long jobId) {

        List<Application> applications = applicationRepository.findByJobId(jobId);

        List<ApplicationResponse> responseList = new ArrayList<>();

        for (Application application : applications) 
        {

            ApplicationResponse response = ApplicationResponse.builder()
                            .applicationId(application.getApplicationId())
                            .candidateId(application.getCandidateId())
                            .jobId(application.getJobId())
                            .applicationDate(application.getApplicationDate())
                            .build();

            responseList.add(response);
        }

        return responseList;
    }
}