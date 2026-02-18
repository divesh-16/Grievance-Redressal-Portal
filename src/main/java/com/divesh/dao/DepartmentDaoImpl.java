package com.divesh.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Department;
import com.divesh.entities.Student;
import com.divesh.util.HibernateUtil;

public class DepartmentDaoImpl implements DepartmentDao
{

	@Override
	public String saveDepartment(Department department) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			
			session.save(department);
			
			txn.commit();
			return RecordStatus.DEPARTMENT_SAVE_SUCCESS.toString();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.DEPARTMENT_SAVE_FAILURE.toString();
		}
	}

	@Override
	public Department fetchDepartmentById(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Department department = session.get(Department.class, id);
			return department;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Department> fetchDepartmentByName(String name) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Department where name LIKE '%"+name+"%'");
			List<Department> list = query.list();
			
			return list;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Department> fetchAll() 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Department ORDER BY deptId");
			List<Department> list = query.list();
			
			return list;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public String modify(Department department) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			
			session.update(department);
			
			txn.commit();
			return RecordStatus.DEPARTMENT_UPDATE_SUCCESS.toString();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.DEPARTMENT_UPDATE_FAILURE.toString();
		}
	}

	@Override
	public String erase(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Department department = session.get(Department.class, id);
			
			if(department == null)
			{
				return RecordStatus.DEPARTMENT_GET_FAILURE.toString();
			}
			
			Transaction txn = session.beginTransaction();
			
			session.delete(department);
			
			txn.commit();
			return RecordStatus.DEPARTMENT_DELETE_SUCCESS.toString();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.DEPARTMENT_DELETE_FAILURE.toString();
		}
	}

}
