package com.divesh.factory;

import com.divesh.service.CategoryService;
import com.divesh.service.CategoryServiceImpl;

public class CategoryServiceFactory 
{
	private static CategoryService service = null;
	
	public static CategoryService getInstanceCategoryService()
	{
		if(service == null)
		{
			service = new CategoryServiceImpl();
		}
		return service;
	}
}
