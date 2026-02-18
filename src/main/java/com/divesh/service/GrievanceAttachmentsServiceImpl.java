package com.divesh.service;

import java.util.List;

import com.divesh.dao.GrievanceAttachmentsDao;
import com.divesh.entities.GrievanceAttachments;
import com.divesh.factory.GrievanceAttachmentsDaoFactory;

public class GrievanceAttachmentsServiceImpl implements GrievanceAttachmentsService
{

	@Override
	public String addGrievanceAttachments(GrievanceAttachments grievanceAttachments) 
	{
		GrievanceAttachmentsDao dao = GrievanceAttachmentsDaoFactory.getInstanceGrievanceAttachmentsDao();
		String status = dao.saveGrievanceAttachments(grievanceAttachments);
		return status;
	}

	@Override
	public GrievanceAttachments getGrievanceAttachmentsById(Integer id) 
	{
		GrievanceAttachmentsDao dao = GrievanceAttachmentsDaoFactory.getInstanceGrievanceAttachmentsDao();
		GrievanceAttachments grievanceAttachments = dao.fetchGrievanceAttachmentsById(id);
		
		return grievanceAttachments;
	}

	@Override
	public List<GrievanceAttachments> getGrievanceAttachmentsByGrievance(Integer gid) 
	{
		GrievanceAttachmentsDao dao = GrievanceAttachmentsDaoFactory.getInstanceGrievanceAttachmentsDao();
		List<GrievanceAttachments> list = dao.fetchGrievanceAttachmentsByGrievance(gid);
		return list;
	}

}
