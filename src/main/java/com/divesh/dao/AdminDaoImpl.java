package com.divesh.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Admin;
import com.divesh.util.HibernateUtil;

public class AdminDaoImpl implements AdminDao
{

	@Override
	public String saveAdmin(Admin admin) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try (Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			
			session.save(admin);
			
			txn.commit();
			return RecordStatus.ADMIN_SAVE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.ADMIN_SAVE_FAILURE.toString();
		}
	}

	@Override
	public Admin fetchAdminById(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try (Session session = sessionFactory.openSession())
		{
			Admin admin = session.get(Admin.class, id);
			
			return admin;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Admin> fetchAdminByName(String name) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try (Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Admin WHERE name like '%"+name+"%'");
			List<Admin> list = query.list();
			
			return list;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Admin> fetchAdminByAddress(String address)
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try (Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Admin WHERE address like '%"+address+"%'");
			List<Admin> list = query.list();
			
			return list;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Admin> fetchAll() 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try (Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Admin");
			List<Admin> list = query.list();
			
			return list;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public String modify(Admin admin) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try (Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			
			session.update(admin);;
			
			txn.commit();
			return RecordStatus.ADMIN_UPDATE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.ADMIN_UPDATE_FAILURE.toString();
		}
	}

	@Override
	public String erase(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try (Session session = sessionFactory.openSession())
		{
			Admin admin = session.get(Admin.class, id);
			
			if(admin == null)
			{
				return RecordStatus.ADMIN_GET_FAILURE.toString();
			}
			
			Transaction txn = session.beginTransaction();
			
			session.delete(admin);;
			
			txn.commit();
			return RecordStatus.ADMIN_DELETE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.ADMIN_DELETE_FAILURE.toString();
		}
	}

	@Override
	public Admin fetchAdminByEmailPassword(String email, String password) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try (Session session = sessionFactory.openSession())
		{
			Query<Admin> query =  session.createQuery("FROM Admin WHERE email = '"+email+"' AND password = '"+password+"'");
			
			List<Admin> list = query.list();
			
			if(list == null)
			{
				return null;
			}
			else
			{
				return list.get(0);
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

}

