package com.divesh.factory;

import com.divesh.service.AdminService;
import com.divesh.service.AdminServiceImpl;

public class AdminServiceFactory 
{
	private static AdminService service = null;
	
	public static AdminService getInstanceAdminService()
	{
		if(service == null)
		{
			service = new AdminServiceImpl();
		}
		
		return service;
	}
}
