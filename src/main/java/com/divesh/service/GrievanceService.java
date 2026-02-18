package com.divesh.service;

import java.util.List;

import com.divesh.entities.Category;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.entities.Grievance;
import com.divesh.entities.GrievanceActionLog;
import com.divesh.entities.Student;

public interface GrievanceService 
{
	public abstract String addGrievance(Grievance grievance);
	public abstract Grievance getGrievanceById(Integer id);
	public abstract List<Grievance> getGrievanceByCategory(Category category); 
	public abstract List<Grievance> getGrievanceByDepartment(Department department); 
	public abstract List<Grievance> getGrievanceByEmployee(Employee employee); 
	public abstract List<Grievance> getGrievanceByStudent(Student student);
	public abstract List<Grievance> getAllGrievance();
	public abstract String assignEmployee(Grievance grievance, Employee employee);
	public abstract String modifyGrievance(Grievance grievance);
	public abstract String eraseGrievance(Integer id);
	
	public abstract Long getGrievanceCount();
	public abstract Long getGrievanceCountByStatus(String status);
	public abstract Long getGrievanceCountByDepartment(Integer deptId);
	public abstract List<Object[]> getGrievanceCountByCategory();
	public abstract List<Object[]> getGrievanceCountByDepartment();
	public abstract List<Object[]> getSLADetails();
	
	public abstract Long getGrievanceCountByEmployee(Integer empId);
	public abstract Long getGrievanceCountPendingByEmployee(Integer empId);
	public abstract Long getGrievanceCountResolvedByEmployee(Integer empId);
	public abstract Long getGrievanceCountBreachedByEmployee(Integer empId);
	
	public abstract String takeAction(GrievanceActionLog log);
	public abstract Grievance getGrievanceByIdAndStudent(Integer gid,Integer sid);
	
}
