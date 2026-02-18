package com.divesh.factory;

import com.divesh.dao.EmployeeDao;
import com.divesh.dao.EmployeeDaoImpl;

public class EmployeeDaoFactory 
{
	private static EmployeeDao dao = null;
	
	public static EmployeeDao getInstanceEmployeeDao()
	{
		if(dao == null)
		{
			dao = new EmployeeDaoImpl();
		}
		
		return dao;
	}
}
