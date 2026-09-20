package com.klef.ms.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.ms.sdp.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> 
{
	
}
