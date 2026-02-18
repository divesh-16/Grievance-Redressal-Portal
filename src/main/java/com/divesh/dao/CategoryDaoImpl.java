package com.divesh.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Category;
import com.divesh.util.HibernateUtil;

public class CategoryDaoImpl implements CategoryDao
{

	@Override
	public String saveCategory(Category category) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			session.save(category);
			
			txn.commit();
			return RecordStatus.CATEGORY_SAVE_SUCCESS.toString();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.CATEGORY_SAVE_FAILURE.toString();
		}
	}

	@Override
	public Category fetchCategoryById(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Category category = session.get(Category.class, id);
			
			return category;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Category> fetchCategoryByName(String name) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Category WHERE name LIKE '%"+name+"%'");
			List<Category> list = query.list();
			
			return list;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	@Override
	public List<Category> fetchCategoryByDepartment(Integer deptId) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Category WHERE deptId = "+deptId);
			List<Category> list = query.list();
			
			return list;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Category> fetchAll() 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Category order by categoryId");
			List<Category> list = query.list();
			
			return list;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public String modify(Category category) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			session.update(category);
			txn.commit();
			
			return RecordStatus.CATEGORY_UPDATE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.CATEGORY_UPDATE_FAILURE.toString();
		}
	}

	@Override
	public String erase(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Category category = session.get(Category.class, id);
			
			if(category==null)
			{
				return RecordStatus.CATEGORY_GET_FAILURE.toString();
			}
			
			Transaction txn = session.beginTransaction();
			session.delete(category);
			txn.commit();
			
			return RecordStatus.CATEGORY_DELETE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.CATEGORY_DELETE_FAILURE.toString();
		}
	}

	

}
