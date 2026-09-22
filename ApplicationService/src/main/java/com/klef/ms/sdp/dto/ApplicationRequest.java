package com.klef.ms.sdp.dto;

import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationRequest {
	
	@Positive(message="id must be positive.")
    private long candidateId;
	@Positive(message="id must be positive.")
    private long jobId;
}