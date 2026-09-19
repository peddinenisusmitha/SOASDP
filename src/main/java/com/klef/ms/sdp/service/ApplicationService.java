package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.entity.Application;

public interface ApplicationService
{
	Application addApplication(Application a);
	Application getApplicationById(long id);
	Application updateApplication(Application a);
	void deleteApplicationById(Long id);
	List<Application> getAllApplications();
	
}
