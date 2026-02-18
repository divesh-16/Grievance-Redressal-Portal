package com.divesh.factory;

import com.divesh.service.GrievanceService;
import com.divesh.service.GrievanceServiceImpl;

public class GrievanceServiceFactory 
{
	private static GrievanceService service = null;
	
	public static GrievanceService getInstanceGrievanceService()
	{
		if(service == null)
		{
			service = new GrievanceServiceImpl();
		}
		return service;
	}
}
