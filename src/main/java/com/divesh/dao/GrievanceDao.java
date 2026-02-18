package com.divesh.dao;

import java.util.List;

import com.divesh.entities.Category;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.entities.Grievance;
import com.divesh.entities.GrievanceActionLog;
import com.divesh.entities.Student;

public interface GrievanceDao 
{
	public abstract String saveGrievance(Grievance grievance);
	public abstract Grievance fetchGrievanceById(Integer id);
	public abstract List<Grievance> fetchGrievanceByCategory(Category category);
	public abstract List<Grievance> fetchGrievanceByDepartment(Department department);
	public abstract List<Grievance> fetchGrievanceByEmployee(Employee employee);
	public abstract List<Grievance> fetchGrievanceByStudent(Student student);
	public abstract List<Grievance> fetchAllGrievance();
	public abstract String assign(Grievance grievance, Employee employee);
	public abstract String modify(Grievance grievance);
	public abstract String erase(Integer id);
	
	public abstract Long fetchGrievanceCount();
	public abstract Long fetchGrievanceCountByStatus(String status);
	public abstract Long fetchGrievanceCountByDepartment(Integer deptId);
	public abstract List<Object[]> fetchGrievanceCountByDepartment();
	public abstract List<Object[]> fetchGrievanceCountByCategory();
	public abstract List<Object[]> fetchSLADetails();
	public abstract Long fetchGrievanceCountByEmployee(Integer empId);
	public abstract Long fetchGrievanceCountPendingByEmployee(Integer empId);
	public abstract Long fetchGrievanceCountResolvedByEmployee(Integer empId);
	public abstract Long fetchGrievanceCountBreachedByEmployee(Integer empId);
	
	public abstract String takeAction(GrievanceActionLog log);
	
	public abstract Grievance fetchGrievanceByIdAndStudent(Integer id,Integer sid);
	
}
