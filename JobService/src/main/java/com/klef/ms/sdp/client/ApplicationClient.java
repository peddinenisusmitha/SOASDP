
package com.klef.ms.sdp.client;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ApplicationService")
public interface ApplicationClient {

    @GetMapping("/application/displayall")
    List<Map<String, Object>> getAllApplications();

    @GetMapping("/application/display/{id}")
    Map<String, Object> getApplicationById(
            @PathVariable("id") Long id);
}
