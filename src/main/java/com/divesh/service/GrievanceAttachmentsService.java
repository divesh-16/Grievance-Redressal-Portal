package com.divesh.service;

import java.util.List;

import com.divesh.entities.GrievanceAttachments;

public interface GrievanceAttachmentsService 
{
	public abstract String addGrievanceAttachments(GrievanceAttachments grievanceAttachments);
	public abstract GrievanceAttachments getGrievanceAttachmentsById(Integer id);
	public abstract List<GrievanceAttachments> getGrievanceAttachmentsByGrievance(Integer gid);
}
