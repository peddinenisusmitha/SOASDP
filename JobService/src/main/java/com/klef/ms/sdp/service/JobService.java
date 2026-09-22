package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.dto.JobRequest;
import com.klef.ms.sdp.dto.JobResponse;

public interface JobService 
{
    JobResponse saveJob(JobRequest request);

    List<JobResponse> getAllJobs();

    JobResponse getJobById(Long id);

    JobResponse updateJob(Long id, JobRequest request);

    void deleteJob(Long id);
}