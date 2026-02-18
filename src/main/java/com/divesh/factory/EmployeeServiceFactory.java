package com.divesh.factory;

import com.divesh.service.EmployeeService;
import com.divesh.service.EmployeeServiceImpl;

public class EmployeeServiceFactory 
{
	private static EmployeeService service = null;
	
	public static EmployeeService getInstanceEmployeeService()
	{
		if(service == null)
		{
			service = new EmployeeServiceImpl();
		}
		
		return service;
	}
}
