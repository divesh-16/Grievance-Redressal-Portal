package com.divesh.factory;

import com.divesh.dao.GrievanceDao;
import com.divesh.dao.GrievanceDaoImpl;

public class GrievanceDaoFactory 
{
	private static GrievanceDao dao = null;
	
	public static GrievanceDao getInstanceGrievanceDao()
	{
		if(dao == null)
		{
			dao = new GrievanceDaoImpl();
		}
		return dao;
	}
	
}
