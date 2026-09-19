package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.entity.Application;
import com.klef.ms.sdp.service.ApplicationService;

@RestController
@RequestMapping("/Application")
public class ApplicationController 
{
	@Autowired
	private ApplicationService applicationService; 
	
	@GetMapping("/")
	public String home()
	{
		return ("welcome to Application Service.");
	}
	@PostMapping("/add")
	public Application addApplication(@RequestBody Application a)
	{
		return applicationService.addApplication(a);
	}
	@GetMapping("/displayall")
	public  List<Application> displayAllApplications()
	{
		return applicationService.getAllApplications();
	}
	@GetMapping("/display/{id}")
	public Application displayById(@PathVariable Long id)
	{
		return applicationService.getApplicationById(id);
	}
	@DeleteMapping("/delete/{id}")
	public void deleteApplication(@PathVariable Long id)
	{
		applicationService.deleteApplicationById(id);
	}
	@PostMapping("/update")
	public void updateApplication(@RequestBody Application a)
	{
		applicationService.updateApplication(a);
	}
}
