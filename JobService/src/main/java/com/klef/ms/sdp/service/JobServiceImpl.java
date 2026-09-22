package com.klef.ms.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.JobRequest;
import com.klef.ms.sdp.dto.JobResponse;
import com.klef.ms.sdp.entity.Job;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.repository.JobRepository;

@Service
public class JobServiceImpl implements JobService 
{
    @Autowired
    private JobRepository repository;

    @Override
    public JobResponse saveJob(JobRequest request) 
    {
        Job job = Job.builder()
                .title(request.getTitle())
                .company(request.getCompany())
                .location(request.getLocation())
                .salary(request.getSalary())
                .description(request.getDescription())
                .build();

        Job savedJob = repository.save(job);

        return mapToResponse(savedJob);
    }

    @Override
    public List<JobResponse> getAllJobs() 
    {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public JobResponse getJobById(Long id) 
    {
        Job job = repository.findById(id)
                .orElseThrow(() -> 
                    new ResourceNotFoundException(
                        "Job not found with id : " + id));

        return mapToResponse(job);
    }

    @Override
    public JobResponse updateJob(
            Long id, 
            JobRequest request) 
    {
        Job job = repository.findById(id)
                .orElseThrow(() -> 
                    new ResourceNotFoundException(
                        "Job not found with id : " + id));

        job.setTitle(request.getTitle());
        job.setCompany(request.getCompany());
        job.setLocation(request.getLocation());
        job.setSalary(request.getSalary());
        job.setDescription(request.getDescription());

        Job updatedJob = repository.save(job);

        return mapToResponse(updatedJob);
    }

    @Override
    public void deleteJob(Long id) 
    {
        Job job = repository.findById(id)
                .orElseThrow(() -> 
                    new ResourceNotFoundException(
                        "Job not found with id : " + id));

        repository.delete(job);
    }

    private JobResponse mapToResponse(Job job) 
    {
        return JobResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .company(job.getCompany())
                .location(job.getLocation())
                .salary(job.getSalary())
                .description(job.getDescription())
                .build();
    }
}