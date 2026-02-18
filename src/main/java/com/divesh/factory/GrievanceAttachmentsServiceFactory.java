package com.divesh.factory;

import com.divesh.service.GrievanceAttachmentsService;
import com.divesh.service.GrievanceAttachmentsServiceImpl;

public class GrievanceAttachmentsServiceFactory 
{
	private static GrievanceAttachmentsService service = null;
	
	public static GrievanceAttachmentsService getInstanceGrievanceAttachmentsService()
	{
		if(service == null)
		{
			service = new GrievanceAttachmentsServiceImpl();
		}
		
		return service;
	}
}
