package com.klef.ms.sdp.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="ApplicationService_Data")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Application 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long applicationId;
	
	@Column
	private long candidateId;
	
	@Column
	private long jobId;
	
	@CreationTimestamp
	private LocalDateTime applicationDate;
}