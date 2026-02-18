package com.divesh.dao;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.divesh.constants.RecordStatus;
import com.divesh.constants.Status;
import com.divesh.entities.Category;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.entities.Grievance;
import com.divesh.entities.GrievanceActionLog;
import com.divesh.entities.Student;
import com.divesh.util.HibernateUtil;

public class GrievanceDaoImpl implements GrievanceDao
{

	@Override
	public String saveGrievance(Grievance grievance) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			
			GrievanceActionLog log = new GrievanceActionLog();
			log.setAction(Status.CREATED.toString().toLowerCase() );
			log.setNewStatus(grievance.getStatus().toString());
			log.setGrievance(grievance);
			
			Category category = grievance.getCategory();
			Department department = category.getDepartment();
			if(department != null)
			{
				grievance.setDepartment(department);
			}
			
			session.save(grievance);
			session.save(log);
			
			txn.commit();
			
			return RecordStatus.GRIEVANCE_SAVE_SUCCESS.toString();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.GRIEVANCE_SAVE_FAILURE.toString();
		}
	}

	@Override
	public Grievance fetchGrievanceById(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Grievance grievance = session.get(Grievance.class, id);
			return grievance;	
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Grievance> fetchGrievanceByCategory(Category category) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Grievance where categoryId = "+category.getCategoryId());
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
	public List<Grievance> fetchGrievanceByDepartment(Department department) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Grievance where deptId = "+department.getDeptId());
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
	public List<Grievance> fetchGrievanceByEmployee(Employee employee) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Grievance where empId = "+employee.getEmpId());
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
	public List<Grievance> fetchGrievanceByStudent(Student student) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Grievance where sid = "+student.getSid());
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
	public String assign(Grievance grievance, Employee employee) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			
			GrievanceActionLog log = new GrievanceActionLog();
			log.setAction(Status.ASSIGNED.toString().toLowerCase() );
			log.setOldStatus(grievance.getStatus().toString());
			log.setNewStatus(Status.ASSIGNED.toString().toLowerCase() );
			log.setGrievance(grievance);
			log.setEmployee(employee);
			
			grievance.setEmployee(employee);
			grievance.setStatus(Status.ASSIGNED );
			
			session.update(grievance);
			session.save(log);
			
			txn.commit();
			return RecordStatus.GRIEVANCE_ASSIGN_SUCCESS.toString();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.GRIEVANCE_ASSIGN_FAILURE.toString();
		}
	}

	

	@Override
	public String modify(Grievance grievance) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			
			Status status = grievance.getStatus();
			
			
			GrievanceActionLog log = new GrievanceActionLog();
			log.setAction(status.toString());
			log.setOldStatus(grievance.getStatus().toString().toLowerCase() );
			log.setNewStatus(status.toString().toLowerCase() );
			log.setGrievance(grievance);
			log.setEmployee(grievance.getEmployee());
			
			Category category = grievance.getCategory();
			Department department = category.getDepartment();
			if(department != null)
			{
				grievance.setDepartment(department);
			}
	
			
			session.update(grievance);
			session.save(log);
			
			txn.commit();
			return RecordStatus.GRIEVANCE_UPDATE_SUCCESS.toString();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.GRIEVANCE_UPDATE_FAILURE.toString();
		}
	}

	@Override
	public String erase(Integer id) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			
			Grievance grievance = session.get(Grievance.class, id);
			if(grievance == null)
			{
				return RecordStatus.GRIEVANCE_GET_FAILURE.toString();
			}
			
			Transaction txn = session.beginTransaction();
			session.delete(grievance);
			txn.commit();
			
			return RecordStatus.GRIEVANCE_DELETE_SUCCESS.toString();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.CATEGORY_DELETE_FAILURE.toString();
		}
	}

	@Override
	public Long fetchGrievanceCount() 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("select count(*) from Grievance");
			List<Long> list = query.list();
			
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

	@Override
	public Long fetchGrievanceCountByStatus(String status) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("select count(*) from Grievance where status='"+status+"'");
			List<Long> list = query.list();
			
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

	@Override
	public Long fetchGrievanceCountByDepartment(Integer deptId) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("select count(*) from Grievance where deptid="+deptId+"");
			List<Long> list = query.list();
			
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

	@Override
	public List<Object[]> fetchGrievanceCountByCategory() 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			// categoryid,count(*) from grievance group by categoryid; name is instead of id
			Query query = session.createQuery("select g.category.name,count(g) from Grievance g group by g.category.name");
			List<Object[]> list = query.list();
			
			return list;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Object[]> fetchGrievanceCountByDepartment() 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			//select deptid,count(*) from grievance group by deptid; name is used instead of id
			Query query = session.createQuery("select g.department.name,count(g) from Grievance g group by g.department.name");
			List<Object[]> list = query.list();
			
			return list;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Grievance> fetchAllGrievance() 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("FROM Grievance order by gid");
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
	public List<Object[]> fetchSLADetails() 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
		    Transaction tx = session.beginTransaction();

		    String hql = """
		    	    select g.gid,
		    	           g.description,
		    	           g.dateCreated,
		    	           g.status,
		    	           e.name,
		    	           c.slaHours
		    	    from Grievance g
		    	    left join g.employee e
		    	    join g.category c
		    	    where g.isDeleted = false
		    	""";

		    List<Object[]> list = session.createQuery(hql, Object[].class).list();

		    LocalDateTime now = LocalDateTime.now();

		    for (Object[] row : list) {

		        Integer gid = (Integer) row[0];
		        LocalDateTime created = (LocalDateTime) row[2];
		        Status status = (Status) row[3];
		        Integer slaHours = (Integer) row[5];

		        if (status != Status.RESOLVED) {

		            LocalDateTime deadline = created.plusHours(slaHours);

		            if (now.isAfter(deadline)) {

		                // 🔴 SLA BREACHED → UPDATE DB
		                session.createQuery("""
		                    update Grievance
		                    set slaBreached = true
		                    where gid = :gid
		                """)
		                .setParameter("gid", gid)
		                .executeUpdate();
		            }
		        }
		    }

		    tx.commit();
		    session.close();

		    return list;	
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Long fetchGrievanceCountByEmployee(Integer empId) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("select count(*) from Grievance where empId="+empId);
			List<Long> list = query.list();
			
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

	@Override
	public Long fetchGrievanceCountPendingByEmployee(Integer empId) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("select count(gid) from Grievance where empId="+empId);
			List<Long> list = query.list();
			
			Query query2 = session.createQuery("select count(gid) from Grievance where status='RESOLVED' and empId="+empId);
			List<Long> list2 = query2.list();
			
			if((list != null || !list.isEmpty()) && (list2 != null || !list2.isEmpty()))
			{
				return (list.get(0)) - (list2.get(0));
			}
			
			return null;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Long fetchGrievanceCountResolvedByEmployee(Integer empId) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("select count(*) from Grievance where empId="+empId+" and status='RESOLVED'");
			List<Long> list = query.list();
			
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

	@Override
	public Long fetchGrievanceCountBreachedByEmployee(Integer empId) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("select count(*) from Grievance where empId="+empId+" and status='BREACHED'");
			List<Long> list = query.list();
			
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

	@Override
	public String takeAction(GrievanceActionLog log) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		try(Session session = sessionFactory.openSession())
		{
			Transaction txn = session.beginTransaction();
			Grievance grievance = log.getGrievance();
			log.setOldStatus(grievance.getStatus().toString().toLowerCase() );
			
			Status status = grievance.getStatus();
			String choice = log.getNewStatus();
			
			switch(choice)
			{
				case "IN_PROGRESS" :
					status = Status.IN_PROGRESS;
					break;
				case "RESOLVED" :
					status = Status.RESOLVED;
					break;
				case "CLOSED" :
					status = Status.CLOSED;
					break;
				case "REJECTED" :
					status = Status.REJECTED;
					break;
			}
			
			grievance.setStatus(status);
			
			log.setGrievance(grievance);
	
			
			session.update(grievance);
			session.save(log);
			
			txn.commit();
			return RecordStatus.GRIEVANCE_UPDATE_SUCCESS.toString();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return RecordStatus.GRIEVANCE_UPDATE_FAILURE.toString();
		}
	}

	@Override
	public Grievance fetchGrievanceByIdAndStudent(Integer id, Integer sid) 
	{
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		
		try(Session session = sessionFactory.openSession())
		{
			Query query = session.createQuery("from Grievance where gid ="+id+" and sid="+sid);
			List<Grievance> list = query.list();
			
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
