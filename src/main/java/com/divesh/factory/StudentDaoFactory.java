package com.divesh.factory;

import com.divesh.dao.StudentDao;
import com.divesh.dao.StudentDaoImpl;

public class StudentDaoFactory 
{
	private static StudentDao dao = null;
	
	public static StudentDao getInstanceStudentDao()
	{
		if(dao == null)
		{
			dao = new StudentDaoImpl();
		}
		
		return dao;
	}
}
