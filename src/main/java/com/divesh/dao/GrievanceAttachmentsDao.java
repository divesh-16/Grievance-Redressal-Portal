package com.divesh.dao;

import java.util.List;

import com.divesh.entities.GrievanceAttachments;

public interface GrievanceAttachmentsDao 
{
	public abstract String saveGrievanceAttachments(GrievanceAttachments grievanceAttachments);
	public abstract GrievanceAttachments fetchGrievanceAttachmentsById(Integer id);
	public abstract List<GrievanceAttachments> fetchGrievanceAttachmentsByGrievance(Integer gid);
}
