package com.divesh.service;

import java.util.List;

import com.divesh.dao.GrievanceDao;
import com.divesh.entities.Category;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.entities.Grievance;
import com.divesh.entities.GrievanceActionLog;
import com.divesh.entities.Student;
import com.divesh.factory.GrievanceDaoFactory;

public class GrievanceServiceImpl implements GrievanceService
{

	@Override
	public String addGrievance(Grievance grievance) 
	{
		grievance.setDescription(grievance.getDescription().toLowerCase());
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		
		String status = dao.saveGrievance(grievance);
		
		return status;
		
	}

	@Override
	public Grievance getGrievanceById(Integer id) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		Grievance grievance = dao.fetchGrievanceById(id);
		if(grievance != null)
		{
			grievance.setDescription(grievance.getDescription().toUpperCase());
		}
		
		return grievance;
	}

	@Override
	public List<Grievance> getGrievanceByCategory(Category category) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		List<Grievance> list = dao.fetchGrievanceByCategory(category);
		
		return list;
	}

	@Override
	public List<Grievance> getGrievanceByDepartment(Department department) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		List<Grievance> list = dao.fetchGrievanceByDepartment(department);
		return list;
	}

	@Override
	public List<Grievance> getGrievanceByEmployee(Employee employee) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		List<Grievance> list = dao.fetchGrievanceByEmployee(employee);
		return list;
	}

	@Override
	public List<Grievance> getGrievanceByStudent(Student student) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		List<Grievance> list = dao.fetchGrievanceByStudent(student);
		return list;
	}

	@Override
	public String assignEmployee(Grievance grievance, Employee employee) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		grievance.setDescription(grievance.getDescription().toLowerCase());
		String status = dao.assign(grievance, employee);
		
		
		return status;
	}

	@Override
	public String modifyGrievance(Grievance grievance) 
	{
		grievance.setDescription(grievance.getDescription().toLowerCase());
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		String status = dao.modify(grievance);
		return status;
	}

	@Override
	public String eraseGrievance(Integer id) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		String status = dao.erase(id);
		return status;
	}

	@Override
	public Long getGrievanceCount() 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		Long count = dao.fetchGrievanceCount();
		return count;
	}

	@Override
	public Long getGrievanceCountByStatus(String status)
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		Long count = dao.fetchGrievanceCountByStatus(status);
		
		return count;
	}

	@Override
	public Long getGrievanceCountByDepartment(Integer deptId) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		Long count = dao.fetchGrievanceCountByDepartment(deptId);
		return count;
	}

	@Override
	public List<Object[]> getGrievanceCountByCategory() 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		List<Object[]> list = dao.fetchGrievanceCountByCategory();
		return list;
	}

	@Override
	public List<Object[]> getGrievanceCountByDepartment() 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		List<Object[]> list = dao.fetchGrievanceCountByDepartment();
		return list;
	}

	@Override
	public List<Grievance> getAllGrievance() 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		List<Grievance> list = dao.fetchAllGrievance();
		return list;
	}

	@Override
	public List<Object[]> getSLADetails() 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		List<Object[]> list = dao.fetchSLADetails();
		return list;
	}

	@Override
	public Long getGrievanceCountByEmployee(Integer empId) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		Long count = dao.fetchGrievanceCountByEmployee(empId);
		return count;
	}

	@Override
	public Long getGrievanceCountPendingByEmployee(Integer empId) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		Long count = dao.fetchGrievanceCountPendingByEmployee(empId);
		return count;
	}

	@Override
	public Long getGrievanceCountResolvedByEmployee(Integer empId) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		Long count = dao.fetchGrievanceCountResolvedByEmployee(empId);
		return count;
	}

	@Override
	public Long getGrievanceCountBreachedByEmployee(Integer empId) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		Long count = dao.fetchGrievanceCountBreachedByEmployee(empId);
		return count;
	}

	@Override
	public String takeAction(GrievanceActionLog log) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		if(log != null)
		{
			log.setAction(log.getAction().toLowerCase());
			log.setNewStatus(log.getNewStatus().toLowerCase());
			log.setOldStatus(log.getOldStatus().toLowerCase());
		}
		String status = dao.takeAction(log);
		return status;
	}

	@Override
	public Grievance getGrievanceByIdAndStudent(Integer gid, Integer sid) 
	{
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		Grievance grievance = dao.fetchGrievanceByIdAndStudent(gid, sid);
		return grievance;
	}

	

}
