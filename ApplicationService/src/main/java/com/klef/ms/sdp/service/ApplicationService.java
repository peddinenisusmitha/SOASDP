package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.dto.ApplicationRequest;
import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.dto.ProfileResponse;

public interface ApplicationService {

    ApplicationResponse addApplication(ApplicationRequest request);

    ApplicationResponse getApplicationById(Long id);

    ApplicationResponse updateApplication(Long id, ApplicationRequest request);

    void deleteApplicationById(Long id);

    List<ApplicationResponse> getAllApplications();
    
    List<ApplicationResponse> getApplicationsByJobId(Long jobId);
    ProfileResponse getProfileById(Long id);


}