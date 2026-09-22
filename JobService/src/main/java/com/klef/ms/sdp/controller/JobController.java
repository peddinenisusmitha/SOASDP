package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.JobRequest;
import com.klef.ms.sdp.dto.JobResponse;
import com.klef.ms.sdp.service.JobService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/job")
public class JobController 
{
    @Autowired
    private JobService service;

    @GetMapping("/")
    public String home()
    {
        return "Job Service Project";
    }

    @Value("${server.port}") // for dynamic port number
    private String port;

    @GetMapping("/instance")
    public String instance()
    {
        return "Job Service instance running on port: " + port;
    }

    @PostMapping("/add")
    public ResponseEntity<JobResponse> saveJob(
            @Valid @RequestBody JobRequest request) 
    {
        return new ResponseEntity<>(
                service.saveJob(request), 
                HttpStatus.CREATED);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<JobResponse>> getAllJobs() 
    {
        System.out.println(
                "Job Service instance running on port: " + port);

        return ResponseEntity.ok(
                service.getAllJobs());
    }

    @GetMapping("/display/{id}")
    public ResponseEntity<JobResponse> getJobById(
            @PathVariable Long id) 
    {
        return ResponseEntity.ok(
                service.getJobById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<JobResponse> updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobRequest request) 
    {
        return ResponseEntity.ok(
                service.updateJob(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteJob(
            @PathVariable Long id) 
    {
        service.deleteJob(id);

        return ResponseEntity.ok(
                "Job deleted successfully.");
    }
}