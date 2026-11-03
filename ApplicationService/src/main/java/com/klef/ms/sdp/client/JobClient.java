
package com.klef.ms.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.klef.ms.sdp.dto.JobResponse;

@FeignClient(name = "JobService", url = "${job.service.url}")
public interface JobClient {

    @GetMapping("/job/display/{id}")
    JobResponse getJobById(@PathVariable("id") Long id);
}
