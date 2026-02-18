package com.divesh.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Grievance;
import com.divesh.entities.Student;
import com.divesh.util.HibernateUtil;

public class StudentDaoImpl implements StudentDao
{

	@Override
	public String saveStudent(Student student) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			session.save(student);
			txn.commit();
			
			return RecordStatus.STUDENT_SAVE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.STUDENT_SAVE_FAILURE.toString();
		}
	}

	@Override
	public Student fetchStudentById(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Student student = session.get(Student.class, id);
			
			return student;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Student> fetchStudentByName(String name) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query<Student> query =  session.createQuery("FROM Student WHERE name LIKE '%"+name+"%'");
			
			List<Student> list = query.list();
			
			return list;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Student> fetchAll() 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query<Student> query =  session.createQuery("FROM Student ORDER BY sid");
			
			List<Student> list = query.list();
			
			return list;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public String modify(Student student) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			
			session.update(student);
			
			txn.commit();
			
			return RecordStatus.STUDENT_UPDATE_SUCCESS.toString();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.STUDENT_UPDATE_FAILURE.toString();
		}
	}

	@Override
	public String erase(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Student student = session.get(Student.class, id);
			if(student == null)
			{
				return RecordStatus.STUDENT_GET_FAILURE.toString();
			}
			
			Transaction txn = session.beginTransaction();
			
			session.delete(student);
			
			txn.commit();
			
			return RecordStatus.STUDENT_DELETE_SUCCESS.toString();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.STUDENT_DELETE_FAILURE.toString();
		}
	}

	@Override
	public List<Student> fetchStudentByAddress(String address) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query<Student> query =  session.createQuery("FROM Student WHERE address LIKE '%"+address+"%'");
			
			List<Student> list = query.list();
			
			return list;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Student fetchStudentByIdPassword(Integer id, String password) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query<Student> query =  session.createQuery("FROM Student WHERE sid = "+id+" AND password = '"+password+"'");
			
			List<Student> list = query.list();
			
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

	@Override
	public List<Grievance> fetchGrievanceOfStudent(Student student) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query<Grievance> query =  session.createQuery("FROM Grievance WHERE sid = "+student.getSid());
			
			List<Grievance> list = query.list();
			
			return list;
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Student fetchStudentByEmailPassword(String email, String password) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query<Student> query =  session.createQuery("FROM Student WHERE email = '"+email+"' AND password = '"+password+"'");
			
			List<Student> list = query.list();
			
			if(list == null || list.isEmpty())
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
