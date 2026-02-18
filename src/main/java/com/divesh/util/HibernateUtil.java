package com.divesh.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.divesh.config.HibernateConfig;

public class HibernateUtil 
{
	private static SessionFactory sessionFactory = null;
	
	public static synchronized SessionFactory getSessionFactory()
	{
		if(sessionFactory == null)
		{
			sessionFactory = new Configuration()
					.configure(HibernateConfig.FILE_NAME)
					.buildSessionFactory();
		}
		
		return sessionFactory;
	}
	
	public static synchronized void closeSessionFactory()
	{
		if(sessionFactory != null)
		{
			sessionFactory.close();
		}
	}
}
