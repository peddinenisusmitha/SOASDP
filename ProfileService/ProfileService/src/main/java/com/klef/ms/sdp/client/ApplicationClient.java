package com.klef.ms.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.klef.ms.sdp.dto.ApplicationResponse;

@FeignClient(name = "ApplicationService")
public interface ApplicationClient {

    @GetMapping("/application/display/{id}")
    ApplicationResponse getApplicationById(@PathVariable Long id);

}