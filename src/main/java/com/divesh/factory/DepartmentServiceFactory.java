package com.divesh.factory;

import com.divesh.service.DepartmentService;
import com.divesh.service.DepartmentServiceImpl;

public class DepartmentServiceFactory 
{
	private static DepartmentService service = null;
	
	public static DepartmentService getInstanceDepartmentService()
	{
		if(service == null)
		{
			service = new DepartmentServiceImpl();
		}
		
		return service;
	}
	
}
