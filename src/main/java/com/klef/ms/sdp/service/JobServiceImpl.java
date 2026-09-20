package com.klef.ms.sdp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.entity.Job;
import com.klef.ms.sdp.repository.*;

@Service
public class JobServiceImpl implements JobService 
{
    @Autowired
    private JobRepository repository;

    @Override
    public Job saveJob(Job job) 
    {
        return repository.save(job);
    }

    @Override
    public List<Job> getAllJobs() 
    {
        return repository.findAll();
    }

    @Override
    public Job getJobById(Long id) 
    {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Job updateJob(Long id, Job job) 
    {
        Job existingJob = repository.findById(id).orElse(null);

        if(existingJob != null)
        {
            existingJob.setTitle(job.getTitle());
            existingJob.setCompany(job.getCompany());
            existingJob.setLocation(job.getLocation());
            existingJob.setSalary(job.getSalary());
            existingJob.setDescription(job.getDescription());

            return repository.save(existingJob);
        }

        return null;
    }

    @Override
    public void deleteJob(Long id) 
    {
        repository.deleteById(id);
    }
}