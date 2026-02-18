package com.divesh.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.GrievanceAttachments;
import com.divesh.util.HibernateUtil;

public class GrievanceAttachmentsDaoImpl implements GrievanceAttachmentsDao
{

	@Override
	public String saveGrievanceAttachments(GrievanceAttachments grievanceAttachments)
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			session.save(grievanceAttachments);
			
			txn.commit();
			return RecordStatus.GRIEVANCE_ATTACHMENTS_SAVE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.GRIEVANCE_ATTACHMENTS_SAVE_FAILURE.toString();
		}
		
	}

	@Override
	public GrievanceAttachments fetchGrievanceAttachmentsById(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			GrievanceAttachments grievanceAttachments = session.get(GrievanceAttachments.class, id);
			
			return grievanceAttachments;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<GrievanceAttachments> fetchGrievanceAttachmentsByGrievance(Integer gid) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM GrievanceAttachments where gid = "+gid);
			List<GrievanceAttachments> list = query.list();
			
			return list;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
}
