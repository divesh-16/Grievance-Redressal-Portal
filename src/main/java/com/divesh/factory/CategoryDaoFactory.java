package com.divesh.factory;

import com.divesh.dao.CategoryDao;
import com.divesh.dao.CategoryDaoImpl;

public class CategoryDaoFactory 
{
	private static CategoryDao dao = null;
	
	public static CategoryDao getInstanceCategoryDao()
	{
		if(dao == null)
		{
			dao = new CategoryDaoImpl();
		}
		
		return dao;
	}
}
