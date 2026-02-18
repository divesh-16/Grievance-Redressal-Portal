package com.divesh.factory;

import com.divesh.dao.AdminDao;
import com.divesh.dao.AdminDaoImpl;

public class AdminDaoFactory 
{
	private static AdminDao dao = null;
	
	public static AdminDao getInstanceAdminDao()
	{
		if(dao == null)
		{
			dao = new AdminDaoImpl();
		}
		
		return dao;
	}
}
