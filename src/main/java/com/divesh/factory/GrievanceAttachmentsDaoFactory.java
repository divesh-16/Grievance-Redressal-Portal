package com.divesh.factory;

import com.divesh.dao.GrievanceAttachmentsDao;
import com.divesh.dao.GrievanceAttachmentsDaoImpl;

public class GrievanceAttachmentsDaoFactory 
{
	private static GrievanceAttachmentsDao dao = null;
	
	public static GrievanceAttachmentsDao getInstanceGrievanceAttachmentsDao()
	{
		if(dao == null)
		{
			dao = new GrievanceAttachmentsDaoImpl();
		}
		
		return dao;
	}
}
