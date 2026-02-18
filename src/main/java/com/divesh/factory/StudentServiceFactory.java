package com.divesh.factory;

import com.divesh.service.StudentService;
import com.divesh.service.StudentServiceImpl;

public class StudentServiceFactory 
{
	private static StudentService service = null;
	public static StudentService getInstanceStudentService()
	{
		if(service == null)
		{
			service = new StudentServiceImpl();
		}
		
		return service;
	}
}
