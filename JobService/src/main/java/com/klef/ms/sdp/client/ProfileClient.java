
package com.klef.ms.sdp.client;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "profileservice")
public interface ProfileClient {

    @GetMapping("/profile/{id}")
    Map<String, Object> getProfileById(
            @PathVariable("id") Long id);
}
