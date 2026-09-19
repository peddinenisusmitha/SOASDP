package com.klef.ms.sdp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.entity.Application;
import com.klef.ms.sdp.repository.ApplicationRepository;

@Service
public class ApplicationServiceImpl implements ApplicationService
{
	
	@Autowired
	private ApplicationRepository applicationRepository;

	@Override
	public Application addApplication(Application a) {
		// TODO Auto-generated method stub
		return applicationRepository.save(a);
	}

	@Override
	public Application getApplicationById(long id) {
		// TODO Auto-generated method stub
		return applicationRepository.findById(id).orElse(null);
	}

	 @Override
	 public Application updateApplication(Application a) {
       return applicationRepository.save(a);
	  }

	@Override
	public void deleteApplicationById(Long id) {
		applicationRepository.deleteById(id);
		
	}

	@Override
	public List<Application> getAllApplications() {
	    return applicationRepository.findAll();
	}
	
}
