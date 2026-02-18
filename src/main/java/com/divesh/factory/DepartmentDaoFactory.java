package com.divesh.factory;

import com.divesh.dao.DepartmentDao;
import com.divesh.dao.DepartmentDaoImpl;

public class DepartmentDaoFactory 
{
	private static DepartmentDao dao = null;
	
	public static DepartmentDao getInstanceDepartmentDao()
	{
		if(dao == null)
		{
			dao = new DepartmentDaoImpl();
		}
		
		return dao;
	}
}
