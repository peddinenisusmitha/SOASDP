
package com.klef.ms.sdp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.klef.ms.sdp.client.ApplicationClient;
import com.klef.ms.sdp.client.ProfileClient;
import com.klef.ms.sdp.dto.JobRequest;
import com.klef.ms.sdp.dto.JobResponse;
import com.klef.ms.sdp.service.JobService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/job")
public class JobController {

    @Autowired
    private JobService service;

    @Autowired
    private ProfileClient profileClient;

    @Autowired
    private ApplicationClient applicationClient;

    @GetMapping("/")
    public String home() {
        return "Job Service Project";
    }
    @PostMapping("/add")
    public ResponseEntity<JobResponse> saveJob(
            @Valid @RequestBody JobRequest request) {
        return new ResponseEntity<>(
                service.saveJob(request), HttpStatus.CREATED);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<JobResponse>> getAllJobs() {
        return ResponseEntity.ok(service.getAllJobs());
    }

    @GetMapping("/display/{id}")
    public ResponseEntity<JobResponse> getJobById(
            @PathVariable Long id) {
        return ResponseEntity.ok(service.getJobById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<JobResponse> updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobRequest request) {
        return ResponseEntity.ok(service.updateJob(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteJob(
            @PathVariable Long id) {
        service.deleteJob(id);
        return ResponseEntity.ok("Job deleted successfully.");
    }

    @GetMapping("/profile/{id}")
    public ResponseEntity<Map<String, Object>> getProfile(
            @PathVariable Long id) {
        return ResponseEntity.ok(profileClient.getProfileById(id));
    }


    @GetMapping("/applications")
    public ResponseEntity<List<Map<String, Object>>> getApplications() {
        return ResponseEntity.ok(
                applicationClient.getAllApplications());
    }

    @GetMapping("/application/{id}")
    public ResponseEntity<Map<String, Object>> getApplication(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                applicationClient.getApplicationById(id));
    }
}
