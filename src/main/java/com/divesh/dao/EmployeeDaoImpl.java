package com.divesh.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.util.HibernateUtil;

public class EmployeeDaoImpl implements EmployeeDao
{

	@Override
	public String saveEmployee(Employee employee) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			
			session.save(employee);
			
			txn.commit();
			
			return RecordStatus.EMPLOYEE_SAVE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.EMPLOYEE_SAVE_FAILURE.toString();
		}
	}

	@Override
	public Employee fetchEmployeeById(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Employee employee = session.get(Employee.class, id);
			
			return employee;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Employee> fetchEmployeeByName(String name) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Employee WHERE name LIKE '%"+name+"%'");
			List<Employee> list = query.list();
			
			return list;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Employee> fetchEmployeeByAddress(String address) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Employee WHERE address LIKE '%"+address+"%'");
			List<Employee> list = query.list();
			
			return list;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Employee> fetchAll() 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Employee order by empId");
			List<Employee> list = query.list();
			
			return list;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public String modify(Employee employee) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			
			session.update(employee);
			
			txn.commit();
			
			return RecordStatus.EMPLOYEE_UPDATE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.EMPLOYEE_UPDATE_FAILURE.toString();
		}
	}

	@Override
	public String erase(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Employee employee = session.get(Employee.class, id);
			
			if(employee == null)
			{
				return RecordStatus.EMPLOYEE_GET_FAILURE.toString();
			}
			
			Transaction txn = session.beginTransaction();
			
			session.delete(employee);
			
			txn.commit();
			
			return RecordStatus.EMPLOYEE_DELETE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.EMPLOYEE_DELETE_FAILURE.toString();
		}
	}

	@Override
	public List<Employee> fetchEmployeeByDeptId(Integer deptId) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Employee WHERE deptId = "+deptId);
			List<Employee> list = query.list();
			
			return list;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Employee fetchEmployeeByIdPassword(Integer id, String password) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Employee WHERE empId = "+id+" AND password = '"+password+"'");
			List<Employee> list = query.list();
			
			if(list != null)
			{
				return list.get(0);
			}
			else
			{
				return null;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Employee fetchEmployeeByEmailPassword(String email, String password) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("from Employee where email='"+email+"' AND password='"+password+"'");
			List<Employee> list = query.list();
			
			if(list != null || !list.isEmpty())
			{
				return list.get(0);
			}
			
			return null;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

}
