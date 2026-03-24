package com.springboot.test.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class EmployeeController {

	
	
	@RequestMapping("/employee")
	
	public String employee()
	
	{
		
		return "Hellow Employee";
	}
	
@RequestMapping("/test")
	
	public String getTest()
{
		
	 return "Hellow TEst";
	}
	
	
}
