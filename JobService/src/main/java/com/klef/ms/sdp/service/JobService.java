package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.entity.*;

public interface JobService 
{
    Job saveJob(Job job);

    List<Job> getAllJobs();

    Job getJobById(Long id);

    Job updateJob(Long id, Job job);

    void deleteJob(Long id);
}