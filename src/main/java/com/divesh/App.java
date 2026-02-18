package com.divesh;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

import com.divesh.constants.RecordStatus;
import com.divesh.constants.Status;
import com.divesh.dao.GrievanceDao;
import com.divesh.entities.Admin;
import com.divesh.entities.Category;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.entities.Grievance;
import com.divesh.entities.Student;
import com.divesh.factory.AdminServiceFactory;
import com.divesh.factory.CategoryServiceFactory;
import com.divesh.factory.DepartmentServiceFactory;
import com.divesh.factory.EmployeeServiceFactory;
import com.divesh.factory.GrievanceDaoFactory;
import com.divesh.factory.GrievanceServiceFactory;
import com.divesh.factory.StudentServiceFactory;
import com.divesh.service.AdminService;
import com.divesh.service.CategoryService;
import com.divesh.service.DepartmentService;
import com.divesh.service.EmployeeService;
import com.divesh.service.GrievanceService;
import com.divesh.service.StudentService;
import com.fasterxml.jackson.core.JsonProcessingException;

public class App {

	public static void main(String[] args) throws JsonProcessingException 
	{
		//optionAddStudent();
		//optionGetStudentById();
		//optionGetStudentByName();
		//optionGetStudentByAddress();
		//optionGetAllStudent();
		//optionModifyStudent();
		//optionEraseStudent();
		
		//optionAddDepartment();
		//optionGetDepartmentById();
		//optionGetDepartmentByName();
		//optionGetAllDepartment();
		//optionModifyDepartment();
		//optionEraseDepartment();
		
		//write for Employee
		//optionAddEmployee();
		//optionGetEmployeeById();
		//optionGetEmployeeByName();
		//optionGetEmployeeByAddress();
		//optionGetAllEmployee();
		//optionModifyEmployee();
		//optionEraseEmployee();
		//optionGetEmployeeByDeptId();
		
		// write for category
		//optionAddCategory();
		//optionGetCategoryById();
		//optionGetCategoryByName();
		//optiongetCategoryByDepartment();
		//optionGetAllCategory();
		//optionModifyCategory();
		//optionEraseCategory();
		
		//write for grievance
		//optionAddGrievance();
		//write gets and assign
		//optionGetGrievanceById();
		// get grievance by category,department, student,employee
		//optionGetGrievanceByCategory();
		//optionGetGrievanceByDepartment();
		//optionGetGrievanceByEmployee();
		//optionGetGrievanceByStudent();
		//optionAssignEmployeeToGrievance();
		//optionModifyGrievance();
		//optionEraseGrievance();
		
		
//		GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
//		System.out.println(grievanceService.getGrievanceCount());
//		System.out.println("Grievance count by open : "+grievanceService.getGrievanceCountByStatus(Status.OPEN.toString()));
//		System.out.println("Grievance count by Deptid : 1 : "+grievanceService.getGrievanceCountByDepartment(1));
//		
		// start with UI
		// Homepage,registration,dashboards for employee,HOD,admin,user(student)
		// complete employee and admin login
		// Complete report complaint, track complaint, send remainder for homepage and studentdashboard.jsp(A pop form should be displaced after the button are pressed)
		// ask gpt to make report complaint self processing.
		
		// create 3 seperate webpages for the 3 buttons. start with report a complaint.
		// rewrite grievance dao and service for attachments.
		// complete track complaint.
		
		// Write code to download image/file
		// the should work until logout not pressed.
		
		
//		ObjectMapper mapper = new ObjectMapper();
//		List<String> L = List.of("OPEN","CLOSED","IN PROGRESS");
//		System.out.println(mapper.writeValueAsString(L));
		
		//optionAddAdmin();
		
		// complete admin login,admin service layer, factory class - dao and service.
		// connect db to admin dashboard.jsp
		// write Comparators - assignment
		// start working on crud operations for all entities in admin module (AdminDashboard)
		// display and update should work or work on them.
		
		
		// Add attribute section,gender,date of birth, and Id proof.
		
		// Add category graph
		
//		GrievanceDao grievanceDao = GrievanceDaoFactory.getInstanceGrievanceDao();
//		List<Object[]> list = grievanceDao.fetchGrievanceCountByCategory();
//		for(Object arr[] : list)
//		{
//			for(Object ob : arr)
//			{
//				System.out.print(ob.toString()+"\t");
//			}
//			System.out.println();
//		}
		
//		GrievanceDao grievanceDao = GrievanceDaoFactory.getInstanceGrievanceDao();
//		List<Object[]> list = grievanceDao.fetchGrievanceCountByDepartment();
//		for(Object arr[] : list)
//		{
//			for(Object ob : arr)
//			{
//				System.out.print(ob.toString()+"\t");
//			}
//			System.out.println();
//		}
		
		
		// include session == null in all CRUD jsps
		// Complete crud operation for employee,category,department,grievance
		// complete grievance update - Servlet 
		// work on delete module of grievance
		// update category table, add time-bound which says the grievance should be solved in that many days.
		// work on sla functionality
		
		
		// start working on employee module - login,logout,dashboard
//		GrievanceDao grievanceDao = GrievanceDaoFactory.getInstanceGrievanceDao();
//		System.out.println(grievanceDao.fetchGrievanceCountByEmployee(1));
//		System.out.println(grievanceDao.fetchGrievanceCountPendingByEmployee(1));
//		System.out.println(grievanceDao.fetchGrievanceCountResolvedByEmployee(1));
//		System.out.println(grievanceDao.fetchGrievanceCountBreachedByEmployee(1));
		
		// start working on action button on employee dashboard
		
		// send all to database in lower case - 
		GrievanceDao dao = GrievanceDaoFactory.getInstanceGrievanceDao();
		Grievance grievance = dao.fetchGrievanceByIdAndStudent(19, 1);
		
		if(grievance != null)
		{
			System.out.println("Grievance Id           : "+grievance.getGid());
			System.out.println("Grievance Description  : "+grievance.getDescription());
			System.out.println("Grievance Status       : "+grievance.getStatus().toString());
			System.out.println("Grievance Created Time : "+grievance.getDateCreated());
			System.out.println("Grievance Updated Time : "+grievance.getLastUpdated());
			Student student = grievance.getStudent();
			System.out.println("Student Details");
			System.out.println("Student ID       : "+student.getSid());
			System.out.println("Student NAME     : "+student.getName());
			System.out.println("Student Address  : "+student.getAddress());
			System.out.println("Student Password : "+student.getPassword());
			
			System.out.println("Student Created  : "+student.getDataCreated());
			System.out.println("Student Updated  : "+student.getLastUpdated());
		}
		else
		{
			System.out.println("Not found");
		}
		
		
	}
	
	public static void optionAddAdmin()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Name : ");
			String name = br.readLine();
			
			System.out.print("Enter Password : ");
			String password = br.readLine();
			
			System.out.print("Enter Address : ");
			String address = br.readLine();
			
			System.out.print("Enter Email : ");
			String email = br.readLine();
			
			Admin admin = new Admin();
			admin.setName(name);
			admin.setAddress(address);
			admin.setPassword(password);
			admin.setEmail(email);
			
			AdminService service = AdminServiceFactory.getInstanceAdminService();
			String status = service.addAdmin(admin);
			
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionEraseGrievance()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Grievance ID : ");
			Integer id = Integer.parseInt(br.readLine());
			
			GrievanceService service = GrievanceServiceFactory.getInstanceGrievanceService();
			String status = service.eraseGrievance(id);
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionModifyGrievance()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter grievance ID to Update : ");
			Integer gid = Integer.parseInt(br.readLine());
			
			GrievanceService service = GrievanceServiceFactory.getInstanceGrievanceService();
			Grievance grievance = service.getGrievanceById(gid);
			if(grievance == null)
			{
				System.out.println("Grievance not found with ID : "+gid);
				return;
			}
			
			System.out.println("For no Input Just Press Enter ");
			
			System.out.print("Old Description : "+grievance.getDescription()+"  New Description : ");
			String newDescription = br.readLine();
			if(!newDescription.isEmpty())
			{
				grievance.setDescription(newDescription);
			}
			// complete modify
			Employee employee = grievance.getEmployee();
			if(employee != null)
			{
				System.out.print("Old Employee Id and name : "+employee.getEmpId()+" , "+employee.getName()+"  New Employee Id to Assign : ");
				String eid = br.readLine();
				if(!eid.isEmpty())
				{
					EmployeeService employeeService = EmployeeServiceFactory.getInstanceEmployeeService();
					Employee newEmployee = employeeService.getEmployeeById(Integer.parseInt(eid));
					if(newEmployee != null)
					{
						grievance.setEmployee(newEmployee);
					}
				}
			}
			else
			{
				System.out.println("Employee Not assigned yet");
			}
			
			System.out.print("Old Category : "+grievance.getCategory().getName()+"  New Category Id to Assign : ");
			String cid = br.readLine();
			if(!cid.isEmpty())
			{
				CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
				Category category = categoryService.getCategoryById(Integer.parseInt(cid));
				grievance.setCategory(category);
				//grievance.setDepartment(category.getDepartment());
			}
			
			System.out.print("Old Status : "+grievance.getStatus().toString()+"  New Status : ");
			System.out.println("Press 1 - "+Status.CREATED.toString());
			System.out.println("Press 2 - "+Status.OPEN.toString());
			System.out.println("Press 3 - "+Status.CLOSED.toString());
			System.out.println("Press 4 - "+Status.ASSIGNED.toString());
			System.out.println("Press 5 - "+Status.IN_PROGRESS.toString());
			System.out.println("Press 6 - "+Status.ESCALATED.toString());
			
			
			String choice = br.readLine();
			
			if(!choice.isEmpty())
			{
				switch(choice)
				{
					case "1" :
						grievance.setStatus(Status.CREATED);
						break;
					case "2" :
						grievance.setStatus(Status.OPEN);
						break;
					case "3" :
						grievance.setStatus(Status.CLOSED);
						break;
					case "4" :
						grievance.setStatus(Status.ASSIGNED);
						break;
					case "5" :
						grievance.setStatus(Status.IN_PROGRESS);
						break;
					case "6" :
						grievance.setStatus(Status.ESCALATED);
						break;
					case "\n":
						break;
					default :
						System.out.println("Invalid input");
				}
			}
			
			Student student = grievance.getStudent();
			System.out.print("Old Student Id and name : "+student.getSid()+" , "+student.getName()+"  New Student Id to Assign : ");
			String sid = br.readLine();
			if(!sid.isEmpty())
			{
				StudentService studentService = StudentServiceFactory.getInstanceStudentService();
				Student newStudent = studentService.getStudentById(Integer.parseInt(sid));
				if(newStudent != null)
				{
					grievance.setStudent(newStudent);
				}
			}
			
			GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
			String status = grievanceService.modifyGrievance(grievance);
			System.out.println(status);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionAssignEmployeeToGrievance()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Grievance Id : ");
			Integer gid = Integer.parseInt(br.readLine());
			
			System.out.print("Enter Employee Id to assign : ");
			Integer eid = Integer.parseInt(br.readLine());
			
			GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
			Grievance grievance = grievanceService.getGrievanceById(gid);
			if(grievance == null)
			{
				System.out.println("Grievance not found with ID : "+gid);
				return;
			}
			
			EmployeeService employeeService = EmployeeServiceFactory.getInstanceEmployeeService();
			Employee employee = employeeService.getEmployeeById(eid);
			if(employee == null)
			{
				System.out.println("Employee not found with ID : "+eid);
				return;
			}
			
			String status = grievanceService.assignEmployee(grievance, employee);
			
			System.out.println(status);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetGrievanceByStudent()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Student Id : ");
			Integer id = Integer.parseInt(br.readLine());
			
			StudentService studentService = StudentServiceFactory.getInstanceStudentService();
			Student student = studentService.getStudentById(id);
			if(student == null)
			{
				System.out.println("Student not found with Id "+id);
				return;
			}
			
			
			GrievanceService service = GrievanceServiceFactory.getInstanceGrievanceService();
			List<Grievance> list = service.getGrievanceByStudent(student);
			if(list == null || list.isEmpty())
			{
				System.out.println("No Grievances found with student : "+student.getName());
				return;
			}
			
			System.out.println("Student ID       : "+student.getSid());
			System.out.println("Student NAME     : "+student.getName());
			System.out.println("Student Address  : "+student.getAddress());
			System.out.println("Student Password : "+student.getPassword());
			
			System.out.println("Student Created  : "+student.getDataCreated());
			System.out.println("Student Updated  : "+student.getLastUpdated());
			
			
			
			
			
			
			for(Grievance grievance: list)
			{
				System.out.println("---------------------------------------------------------------------------------");
				System.out.println("Grievance Id           : "+grievance.getGid());
				System.out.println("Grievance Description  : "+grievance.getDescription());
				System.out.println("Grievance Status       : "+grievance.getStatus().toString());
				System.out.println("Grievance Created Time : "+grievance.getDateCreated());
				System.out.println("Grievance Updated Time : "+grievance.getLastUpdated());
				
				Employee employee = grievance.getEmployee();
				System.out.println("Employee Details : ");
				if(employee == null)
				{
					System.out.println("Employee not assigned yet");
				}
				else
				{
					System.out.println("Employee  ID      : "+employee.getEmpId());
					System.out.println("Employee Name     : "+employee.getName());
					System.out.println("Employee Address  : "+employee.getAddress());
					System.out.println("Employee password : "+employee.getPassword());
					System.out.println("Employee email    : "+employee.getEmail());
					System.out.println("Employee Created  : "+employee.getDataCreated());
					System.out.println("Employee Updated  : "+employee.getLastUpdated());
					
				}
				
				Category category = grievance.getCategory();
				if(category == null)
				{
					System.out.println("Category not assigned yet");
				}
				else
				{
					System.out.println("Category ID      : "+category.getCategoryId());
					System.out.println("Category Name    : "+category.getName());
					
					Department department = category.getDepartment();
					
					
					System.out.println("Department ID      : "+department.getDeptId());
					System.out.println("Department Name    : "+department.getName());
					System.out.println("Department HOD     : "+department.getHOD());
					System.out.println("Department Contact : "+department.getContact());
					
					System.out.println("Department Created : "+department.getDataCreated());
					System.out.println("Department Updated : "+department.getLastUpdated());
				}
				
				
				
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetGrievanceByEmployee()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Employee Id : ");
			Integer id = Integer.parseInt(br.readLine());
			
			EmployeeService employeeService = EmployeeServiceFactory.getInstanceEmployeeService();
			Employee employee = employeeService.getEmployeeById(id);
			if(employee == null)
			{
				System.out.println("Employee not found with Id "+id);
				return;
			}
			
			
			GrievanceService service = GrievanceServiceFactory.getInstanceGrievanceService();
			List<Grievance> list = service.getGrievanceByEmployee(employee);
			if(list == null || list.isEmpty())
			{
				System.out.println("No Grievances found with employees : "+employee.getName());
				return;
			}
			
			System.out.println("Employee  ID      : "+employee.getEmpId());
			System.out.println("Employee Name     : "+employee.getName());
			System.out.println("Employee Address  : "+employee.getAddress());
			System.out.println("Employee password : "+employee.getPassword());
			System.out.println("Employee email    : "+employee.getEmail());
			System.out.println("Employee Created  : "+employee.getDataCreated());
			System.out.println("Employee Updated  : "+employee.getLastUpdated());
			
			
			Department department = employee.getDepartment();
			System.out.println("Employee's department details : ");
			System.out.println("Department ID      : "+department.getDeptId());
			System.out.println("Department Name    : "+department.getName());
			System.out.println("Department HOD     : "+department.getHOD());
			System.out.println("Department Contact : "+department.getContact());
			
			System.out.println("Department Created : "+department.getDataCreated());
			System.out.println("Department Updated : "+department.getLastUpdated());
			
			
			
			for(Grievance grievance: list)
			{
				System.out.println("Grievance Id           : "+grievance.getGid());
				System.out.println("Grievance Description  : "+grievance.getDescription());
				System.out.println("Grievance Status       : "+grievance.getStatus().toString());
				System.out.println("Grievance Created Time : "+grievance.getDateCreated());
				System.out.println("Grievance Updated Time : "+grievance.getLastUpdated());
				Student student = grievance.getStudent();
				System.out.println("Student Details");
				System.out.println("Student ID       : "+student.getSid());
				System.out.println("Student NAME     : "+student.getName());
				System.out.println("Student Address  : "+student.getAddress());
				System.out.println("Student Password : "+student.getPassword());
				
				System.out.println("Student Created  : "+student.getDataCreated());
				System.out.println("Student Updated  : "+student.getLastUpdated());
				
				Category category = grievance.getCategory();
				System.out.println("Category Details : ");
				System.out.println("Category ID      : "+category.getCategoryId());
				System.out.println("Category Name    : "+category.getName());
				
				
				
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetGrievanceByDepartment()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Department Id : ");
			Integer id = Integer.parseInt(br.readLine());
			
			DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
			Department department = departmentService.getDepartmentById(id);
			if(department == null)
			{
				System.out.println("Department not found with Id "+id);
				return;
			}
			
			
			GrievanceService service = GrievanceServiceFactory.getInstanceGrievanceService();
			List<Grievance> list = service.getGrievanceByDepartment(department);
			if(list == null || list.isEmpty())
			{
				System.out.println("No Grievances found with departement : "+department.getName());
				return;
			}
			
			System.out.println("Department Details : ");
			System.out.println("Department ID      : "+department.getDeptId());
			System.out.println("Department Name    : "+department.getName());
			System.out.println("Department HOD     : "+department.getHOD());
			System.out.println("Department Contact : "+department.getContact());
			
			System.out.println("Department Created : "+department.getDataCreated());
			System.out.println("Department Updated : "+department.getLastUpdated());
			
			for(Grievance grievance: list)
			{
				System.out.println("Grievance Id           : "+grievance.getGid());
				System.out.println("Grievance Description  : "+grievance.getDescription());
				System.out.println("Grievance Status       : "+grievance.getStatus().toString());
				System.out.println("Grievance Created Time : "+grievance.getDateCreated());
				System.out.println("Grievance Updated Time : "+grievance.getLastUpdated());
				Student student = grievance.getStudent();
				System.out.println("Student Details");
				System.out.println("Student ID       : "+student.getSid());
				System.out.println("Student NAME     : "+student.getName());
				System.out.println("Student Address  : "+student.getAddress());
				System.out.println("Student Password : "+student.getPassword());
				
				System.out.println("Student Created  : "+student.getDataCreated());
				System.out.println("Student Updated  : "+student.getLastUpdated());
				
				Category category = grievance.getCategory();
				System.out.println("Category Details : ");
				System.out.println("Category ID      : "+category.getCategoryId());
				System.out.println("Category Name    : "+category.getName());
				
				Employee employee = grievance.getEmployee();
				System.out.println("Employee Details : ");
				if(employee == null)
				{
					System.out.println("Employee not assigned yet");
				}
				else
				{
					System.out.println("Employee  ID      : "+employee.getEmpId());
					System.out.println("Employee Name     : "+employee.getName());
					System.out.println("Employee Address  : "+employee.getAddress());
					System.out.println("Employee password : "+employee.getPassword());
					System.out.println("Employee email    : "+employee.getEmail());
					System.out.println("Employee Created  : "+employee.getDataCreated());
					System.out.println("Employee Updated  : "+employee.getLastUpdated());
					
					System.out.println("---------------------------------------------------------------------------------");
				}
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetGrievanceByCategory()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Category Id : ");
			Integer id = Integer.parseInt(br.readLine());
			
			CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
			Category category = categoryService.getCategoryById(id);
			if(category == null)
			{
				System.out.println("Category not found with Id "+id);
				return;
			}
			
			
			GrievanceService service = GrievanceServiceFactory.getInstanceGrievanceService();
			List<Grievance> list = service.getGrievanceByCategory(category);
			if(list == null || list.isEmpty())
			{
				System.out.println("No Grievances found with categoey : "+category.getName());
				return;
			}
			
			
			System.out.println("Category Details : ");
			System.out.println("Category ID      : "+category.getCategoryId());
			System.out.println("Category Name    : "+category.getName());
			
			Department department = category.getDepartment();
			
			System.out.println("Department Details : ");
			System.out.println("Department ID      : "+department.getDeptId());
			System.out.println("Department Name    : "+department.getName());
			System.out.println("Department HOD     : "+department.getHOD());
			System.out.println("Department Contact : "+department.getContact());
			
			System.out.println("Department Created : "+department.getDataCreated());
			System.out.println("Department Updated : "+department.getLastUpdated());
			
			for(Grievance grievance: list)
			{
				System.out.println("Grievance Id           : "+grievance.getGid());
				System.out.println("Grievance Description  : "+grievance.getDescription());
				System.out.println("Grievance Status       : "+grievance.getStatus().toString());
				System.out.println("Grievance Created Time : "+grievance.getDateCreated());
				System.out.println("Grievance Updated Time : "+grievance.getLastUpdated());
				Student student = grievance.getStudent();
				System.out.println("Student Details");
				System.out.println("Student ID       : "+student.getSid());
				System.out.println("Student NAME     : "+student.getName());
				System.out.println("Student Address  : "+student.getAddress());
				System.out.println("Student Password : "+student.getPassword());
				
				System.out.println("Student Created  : "+student.getDataCreated());
				System.out.println("Student Updated  : "+student.getLastUpdated());
				Employee employee = grievance.getEmployee();
				System.out.println("Employee Details : ");
				if(employee == null)
				{
					System.out.println("Employee not assigned yet");
				}
				else
				{
					System.out.println("Employee  ID      : "+employee.getEmpId());
					System.out.println("Employee Name     : "+employee.getName());
					System.out.println("Employee Address  : "+employee.getAddress());
					System.out.println("Employee password : "+employee.getPassword());
					System.out.println("Employee email    : "+employee.getEmail());
					System.out.println("Employee Created  : "+employee.getDataCreated());
					System.out.println("Employee Updated  : "+employee.getLastUpdated());
					
					System.out.println("---------------------------------------------------------------------------------");
				}
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetGrievanceById()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Grievance ID : ");
			Integer id = Integer.parseInt(br.readLine());
			
			GrievanceService service = GrievanceServiceFactory.getInstanceGrievanceService();
			Grievance grievance = service.getGrievanceById(id);
			
			if(grievance == null)
			{
				System.out.println("Grievance not found with id : "+id);
				return;
			}
			
			System.out.println("Grievance Id           : "+grievance.getGid());
			System.out.println("Grievance Description  : "+grievance.getDescription());
			System.out.println("Grievance Status       : "+grievance.getStatus().toString());
			System.out.println("Grievance Created Time : "+grievance.getDateCreated());
			System.out.println("Grievance Updated Time : "+grievance.getLastUpdated());
			Student student = grievance.getStudent();
			System.out.println("Student Details");
			System.out.println("Student ID       : "+student.getSid());
			System.out.println("Student NAME     : "+student.getName());
			System.out.println("Student Address  : "+student.getAddress());
			System.out.println("Student Password : "+student.getPassword());
			
			System.out.println("Student Created  : "+student.getDataCreated());
			System.out.println("Student Updated  : "+student.getLastUpdated());
			Employee employee = grievance.getEmployee();
			System.out.println("Employee Details : ");
			if(employee == null)
			{
				System.out.println("Employee not assigned yet");
			}
			else
			{
				System.out.println("Employee  ID      : "+employee.getEmpId());
				System.out.println("Employee Name     : "+employee.getName());
				System.out.println("Employee Address  : "+employee.getAddress());
				System.out.println("Employee password : "+employee.getPassword());
				System.out.println("Employee email    : "+employee.getEmail());
				System.out.println("Employee Created  : "+employee.getDataCreated());
				System.out.println("Employee Updated  : "+employee.getLastUpdated());
			}
			Category category = grievance.getCategory();
			if(category == null)
			{
				System.out.println("Category not assigned yet");
			}
			else
			{
				System.out.println("Category ID      : "+category.getCategoryId());
				System.out.println("Category Name    : "+category.getName());
				
				Department department = category.getDepartment();
				
				
				System.out.println("Department ID      : "+department.getDeptId());
				System.out.println("Department Name    : "+department.getName());
				System.out.println("Department HOD     : "+department.getHOD());
				System.out.println("Department Contact : "+department.getContact());
				
				System.out.println("Department Created : "+department.getDataCreated());
				System.out.println("Department Updated : "+department.getLastUpdated());
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionAddGrievance()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Student id : ");
			Integer id  = Integer.parseInt(br.readLine());
			
			StudentService studentService = StudentServiceFactory.getInstanceStudentService();
			Student student = studentService.getStudentById(id);
			
			System.out.print("Enter Category id : ");
			Integer cid  = Integer.parseInt(br.readLine());
			CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
			Category category = categoryService.getCategoryById(cid);
			
			if(student == null)
			{
				System.out.println("Student with Id"+id+" not found, Invalid student id");
				return;
			}
			
			if(category == null)
			{
				System.out.println("Category with Id"+cid+" not found, Invalid Category id");
				return;
			}
			
			System.out.print("Enter Description :");
			String description = br.readLine();
			
			Grievance grievance = new Grievance();
			grievance.setStudent(student);
			grievance.setDescription(description);
			grievance.setCategory(category);
			
			//Decide how to save actionlog and grievance
			
			GrievanceService service = GrievanceServiceFactory.getInstanceGrievanceService();
			String status = service.addGrievance(grievance);
			
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionEraseCategory()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Category ID : ");
			Integer id = Integer.parseInt(br.readLine());
			
			CategoryService service = CategoryServiceFactory.getInstanceCategoryService();
				
			String status = service.eraseCategory(id);
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionModifyCategory()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Category ID : ");
			Integer id = Integer.parseInt(br.readLine());
			
			CategoryService service = CategoryServiceFactory.getInstanceCategoryService();
			
			Category category = service.getCategoryById(id);
			
			if(category == null)
			{
				System.out.println("Category with "+id+" is not present");
				return;
			}
			System.out.println("For No Input Just Press Enter");
		    
		    System.out.print("Old Name : "+category.getName()+" New Name : ");
		    String name = br.readLine();
		    if(!name.isEmpty())
		    {
		    	category.setName(name);
		    }
				
			
			System.out.print("Old Department Name : "+category.getDepartment().getName()+" ,ID :"+category.getDepartment().getDeptId()+" New Department ID : ");
			String deptId = br.readLine();
			if(!deptId.isEmpty())
			{
				DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
				Department department = departmentService.getDepartmentById(Integer.parseInt(deptId));
				if(department == null)
				{
					System.out.println("Departement with id : "+deptId+" does not exists");
					return;
				}
				category.setDepartment(department);
			}
			
			String status = service.modifyCategory(category);
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetAllCategory()
	{
		try
		{
			CategoryService service = CategoryServiceFactory.getInstanceCategoryService();
			List<Category> list = service.getAllCategory();
			if(list == null || list.isEmpty())
			{
				System.out.println("No Category present ");
				return;
			}
			
			for(Category category : list)
			{
				System.out.println("------------------------------------------------------------------------");
				System.out.println("Category ID      : "+category.getCategoryId());
				System.out.println("Category Name    : "+category.getName());
				
				Department department = category.getDepartment();
				
				
				System.out.println("Department ID      : "+department.getDeptId());
				System.out.println("Department Name    : "+department.getName());
				System.out.println("Department HOD     : "+department.getHOD());
				System.out.println("Department Contact : "+department.getContact());
				
				System.out.println("Department Created : "+department.getDataCreated());
				System.out.println("Department Updated : "+department.getLastUpdated());
				
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optiongetCategoryByDepartment()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter ID of Department : ");
			Integer id = Integer.parseInt(br.readLine());
			
			DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
			Department department = departmentService.getDepartmentById(id);
			
			if(department == null)
			{
				System.out.println("Department does not exists with id : "+id);
				return;
			}
			
			CategoryService service = CategoryServiceFactory.getInstanceCategoryService();
			List<Category> list = service.getCategoryByDepartment(id);
			
			System.out.println("Department ID      : "+department.getDeptId());
			System.out.println("Department Name    : "+department.getName());
			System.out.println("Department HOD     : "+department.getHOD());
			System.out.println("Department Contact : "+department.getContact());
			
			System.out.println("Department Created : "+department.getDataCreated());
			System.out.println("Department Updated : "+department.getLastUpdated());
			
			for(Category category : list)
			{
				System.out.println("------------------------------------------------------------------------");
				System.out.println("Category ID      : "+category.getCategoryId());
				System.out.println("Category Name    : "+category.getName());
				
				
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetCategoryByName()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Name of Category : ");
			String name = br.readLine();
			CategoryService service = CategoryServiceFactory.getInstanceCategoryService();
			List<Category> list = service.getCategoryByName(name);
			if(list == null || list.isEmpty())
			{
				System.out.println("No Category present with name "+name);
				return;
			}
			
			for(Category category : list)
			{
				System.out.println("------------------------------------------------------------------------");
				System.out.println("Category ID      : "+category.getCategoryId());
				System.out.println("Category Name    : "+category.getName());
				
				Department department = category.getDepartment();
				
				
				System.out.println("Department ID      : "+department.getDeptId());
				System.out.println("Department Name    : "+department.getName());
				System.out.println("Department HOD     : "+department.getHOD());
				System.out.println("Department Contact : "+department.getContact());
				
				System.out.println("Department Created : "+department.getDataCreated());
				System.out.println("Department Updated : "+department.getLastUpdated());
				
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetCategoryById()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter ID of Category : ");
			Integer id = Integer.parseInt(br.readLine());
			CategoryService service = CategoryServiceFactory.getInstanceCategoryService();
			Category category = service.getCategoryById(id);
			if(category == null)
			{
				System.out.println("No Category present with ID "+id);
				return;
			}
			
			System.out.println("Category ID      : "+category.getCategoryId());
			System.out.println("Category Name    : "+category.getName());
			
			Department department = category.getDepartment();
			
			
			System.out.println("Department ID      : "+department.getDeptId());
			System.out.println("Department Name    : "+department.getName());
			System.out.println("Department HOD     : "+department.getHOD());
			System.out.println("Department Contact : "+department.getContact());
			
			System.out.println("Department Created : "+department.getDataCreated());
			System.out.println("Department Updated : "+department.getLastUpdated());
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionAddCategory()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Name of Category : ");
			String name = br.readLine();
			
			
			System.out.print("Enter Department ID of Category : ");
			Integer deptId = Integer.parseInt(br.readLine());
			
			DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
			Department department = departmentService.getDepartmentById(deptId);
			
			if(department == null)
			{
				System.out.println("There is not department with id "+deptId);
				return;
			}
			
			Category category = new Category();
			category.setName(name);
			category.setDepartment(department);
			
			CategoryService service = CategoryServiceFactory.getInstanceCategoryService();
			String status = service.addCategory(category);
			
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetEmployeeByDeptId()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Department ID : ");
			Integer deptId =Integer.parseInt(br.readLine());
			
			DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
			Department department = departmentService.getDepartmentById(deptId);
			
			if(department == null)
			{
				System.out.println("Department does not exists with id : "+deptId);
				return;
			}
			
			EmployeeService service = EmployeeServiceFactory.getInstanceEmployeeService();
			List<Employee> list = service.getEmployeeByDeptId(deptId);
			if(list == null || list.isEmpty())
			{
				System.out.println("Employees with DeptId : "+deptId+" is not present");
				return;
			}
			
			System.out.println("Department ID      : "+department.getDeptId());
			System.out.println("Department Name    : "+department.getName());
			System.out.println("Department HOD     : "+department.getHOD());
			System.out.println("Department Contact : "+department.getContact());
			
			System.out.println("Department Created : "+department.getDataCreated());
			System.out.println("Department Updated : "+department.getLastUpdated());
			
			for(Employee employee : list)
			{
				System.out.println("Employee  ID      : "+employee.getEmpId());
				System.out.println("Employee Name     : "+employee.getName());
				System.out.println("Employee Address  : "+employee.getAddress());
				System.out.println("Employee password : "+employee.getPassword());
				System.out.println("Employee email    : "+employee.getEmail());
				System.out.println("Employee Created  : "+employee.getDataCreated());
				System.out.println("Employee Updated  : "+employee.getLastUpdated());
				
				
				
				System.out.println("--------------------------------------------------------------------");
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionEraseEmployee()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Employee ID to delete: ");
			Integer id = Integer.parseInt(br.readLine());
			
			EmployeeService service = EmployeeServiceFactory.getInstanceEmployeeService();
			String status = service.eraseEmployee(id);
			
			System.out.println(status);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionModifyEmployee()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Employee ID : ");
			Integer id = Integer.parseInt(br.readLine());
			
			EmployeeService service = EmployeeServiceFactory.getInstanceEmployeeService();
			
			Employee employee = service.getEmployeeById(id);
			
			if(employee == null)
			{
				System.out.println("Employee with "+id+" is not present");
				return;
			}
			System.out.println("For No Input Just Press Enter");
		    
		    System.out.print("Old Name : "+employee.getName()+" New Name : ");
		    String name = br.readLine();
		    if(!name.isEmpty())
		    {
		    	employee.setName(name);
		    }
			
			
			
			System.out.print("Old Password : "+employee.getPassword()+" New Password : ");
			String password = br.readLine();
			if(!password.isEmpty())
			{
				employee.setPassword(password);
			}
			
			System.out.print("Old Address : "+employee.getAddress()+" New Address : ");
			String address = br.readLine();
			if(!address.isEmpty())
			{
				employee.setAddress(address);
			}
			
			System.out.print("Old Email : "+employee.getEmail()+" New Email : ");
			String email = br.readLine();
			if(!email.isEmpty())
			{
				employee.setEmail(email);
			}
			
			System.out.print("Old Department Name : "+employee.getDepartment().getName()+" ,ID :"+employee.getDepartment().getDeptId()+" New Department ID : ");
			String deptId = br.readLine();
			if(!deptId.isEmpty())
			{
				DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
				Department department = departmentService.getDepartmentById(Integer.parseInt(deptId));
				if(department == null)
				{
					System.out.println("Departement with id : "+deptId+" does not exists");
					return;
				}
				employee.setDepartment(department);
			}
			
			String status = service.modifyEmployee(employee);
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetAllEmployee()
	{
		try
		{
			EmployeeService service = EmployeeServiceFactory.getInstanceEmployeeService();
			List<Employee> list = service.getAllEmployee();
			if(list == null || list.isEmpty())
			{
				System.out.println("Employees are not present");
				return;
			}
			
			for(Employee employee : list)
			{
				System.out.println("Employee  ID      : "+employee.getEmpId());
				System.out.println("Employee Name     : "+employee.getName());
				System.out.println("Employee Address  : "+employee.getAddress());
				System.out.println("Employee password : "+employee.getPassword());
				System.out.println("Employee email    : "+employee.getEmail());
				System.out.println("Employee Created  : "+employee.getDataCreated());
				System.out.println("Employee Updated  : "+employee.getLastUpdated());
				
				
				Department department = employee.getDepartment();
				
				System.out.println("Department ID      : "+department.getDeptId());
				System.out.println("Department Name    : "+department.getName());
				System.out.println("Department HOD     : "+department.getHOD());
				System.out.println("Department Contact : "+department.getContact());
				
				System.out.println("Department Created : "+department.getDataCreated());
				System.out.println("Department Updated : "+department.getLastUpdated());
				
				System.out.println("--------------------------------------------------------------------");
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetEmployeeByAddress()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Employee Address : ");
			String address = br.readLine();
			
			EmployeeService service = EmployeeServiceFactory.getInstanceEmployeeService();
			List<Employee> list = service.getEmployeeByAddress(address);
			if(list == null || list.isEmpty())
			{
				System.out.println("Employee with address : "+address+" is not present");
				return;
			}
			
			for(Employee employee : list)
			{
				System.out.println("Employee  ID      : "+employee.getEmpId());
				System.out.println("Employee Name     : "+employee.getName());
				System.out.println("Employee Address  : "+employee.getAddress());
				System.out.println("Employee password : "+employee.getPassword());
				System.out.println("Employee email    : "+employee.getEmail());
				System.out.println("Employee Created  : "+employee.getDataCreated());
				System.out.println("Employee Updated  : "+employee.getLastUpdated());
				
				
				Department department = employee.getDepartment();
				
				System.out.println("Department ID      : "+department.getDeptId());
				System.out.println("Department Name    : "+department.getName());
				System.out.println("Department HOD     : "+department.getHOD());
				System.out.println("Department Contact : "+department.getContact());
				
				System.out.println("Department Created : "+department.getDataCreated());
				System.out.println("Department Updated : "+department.getLastUpdated());
				
				System.out.println("--------------------------------------------------------------------");
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetEmployeeByName()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Employee Name : ");
			String name = br.readLine();
			
			EmployeeService service = EmployeeServiceFactory.getInstanceEmployeeService();
			List<Employee> list = service.getEmployeeByName(name);
			if(list == null || list.isEmpty())
			{
				System.out.println("Employee with Name : "+name+" is not present");
				return;
			}
			
			for(Employee employee : list)
			{
				System.out.println("Employee  ID      : "+employee.getEmpId());
				System.out.println("Employee Name     : "+employee.getName());
				System.out.println("Employee Address  : "+employee.getAddress());
				System.out.println("Employee password : "+employee.getPassword());
				System.out.println("Employee email    : "+employee.getEmail());
				System.out.println("Employee Created  : "+employee.getDataCreated());
				System.out.println("Employee Updated  : "+employee.getLastUpdated());
				
				
				Department department = employee.getDepartment();
				
				System.out.println("Department ID      : "+department.getDeptId());
				System.out.println("Department Name    : "+department.getName());
				System.out.println("Department HOD     : "+department.getHOD());
				System.out.println("Department Contact : "+department.getContact());
				
				System.out.println("Department Created : "+department.getDataCreated());
				System.out.println("Department Updated : "+department.getLastUpdated());
				
				System.out.println("--------------------------------------------------------------------");
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetEmployeeById()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Employee ID : ");
			Integer id = Integer.parseInt(br.readLine());
			
			EmployeeService service = EmployeeServiceFactory.getInstanceEmployeeService();
			Employee employee = service.getEmployeeById(id);
			if(employee == null)
			{
				System.out.println("Department with ID : "+id+" is not present");
				return;
			}
			
			System.out.println("Employee  ID      : "+employee.getEmpId());
			System.out.println("Employee Name     : "+employee.getName());
			System.out.println("Employee Address  : "+employee.getAddress());
			System.out.println("Employee password : "+employee.getPassword());
			System.out.println("Employee email    : "+employee.getEmail());
			System.out.println("Employee Created  : "+employee.getDataCreated());
			System.out.println("Employee Updated  : "+employee.getLastUpdated());
			
			
			Department department = employee.getDepartment();
			
			System.out.println("Department ID      : "+department.getDeptId());
			System.out.println("Department Name    : "+department.getName());
			System.out.println("Department HOD     : "+department.getHOD());
			System.out.println("Department Contact : "+department.getContact());
			
			System.out.println("Department Created : "+department.getDataCreated());
			System.out.println("Department Updated : "+department.getLastUpdated());
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionAddEmployee()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Name of Employee : ");
			String name = br.readLine();
			
			System.out.print("Enter Password of Employee : ");
			String password = br.readLine();
			
			System.out.print("Enter Address of Employee  : ");
			String address = br.readLine();
			
			System.out.print("Enter Email of Employee : ");
			String email = br.readLine();
			
			System.out.print("Enter Department ID of Employee : ");
			Integer deptId = Integer.parseInt(br.readLine());
			
			DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
			Department department = departmentService.getDepartmentById(deptId);
			
			if(department == null)
			{
				System.out.println("There is not department with id "+deptId);
				return;
			}
			
			Employee employee = new Employee();
			employee.setName(name);
			employee.setAddress(address);
			employee.setPassword(password);
			employee.setEmail(email);
			employee.setDepartment(department);
			
			EmployeeService service = EmployeeServiceFactory.getInstanceEmployeeService();
			String status = service.addEmployee(employee);
			
			
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionEraseDepartment()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Department : ");
			Integer id = Integer.parseInt(br.readLine());
			
			DepartmentService service = DepartmentServiceFactory.getInstanceDepartmentService();
			String status = service.eraseDepartment(id);
			
			System.out.println(status);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionModifyDepartment()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Department ID : ");
			Integer id = Integer.parseInt(br.readLine());
			
			DepartmentService service = DepartmentServiceFactory.getInstanceDepartmentService();
			
			Department department = service.getDepartmentById(id);
			
			if(department == null)
			{
				System.out.println("Department with "+id+" is not present");
				return;
			}
			System.out.println("For No Input Just Press Enter");
    	    
    	    System.out.print("Old Name : "+department.getName()+" New Name : ");
    	    String name = br.readLine();
    	    if(!name.isEmpty())
    	    {
    	    	department.setName(name);
    	    }
			
			
			
			System.out.print("Old Contact : "+department.getContact()+" New Contact : ");
			String contact = br.readLine();
			if(!contact.isEmpty())
			{
				department.setContact(contact);
			}
			
			System.out.print("Old HOD : "+department.getHOD()+" New HOD : ");
			String hod = br.readLine();
			if(!hod.isEmpty())
			{
				department.setHOD(hod);
			}
			
			
			
			
			
			String status = service.modifyDepartment(department);
			
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetAllDepartment()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			
			DepartmentService service = DepartmentServiceFactory.getInstanceDepartmentService();
			List<Department> list = service.getAllDepartment();
			if(list == null || list.isEmpty())
			{
				System.out.println(RecordStatus.DEPARTMENT_GET_FAILURE);
				return;
			}
			
			for(Department department: list)
			{
				System.out.println("Department ID      : "+department.getDeptId());
				System.out.println("Department Name    : "+department.getName());
				System.out.println("Department HOD     : "+department.getHOD());
				System.out.println("Department Contact : "+department.getContact());
				
				System.out.println("Department Created : "+department.getDataCreated());
				System.out.println("Department Updated : "+department.getLastUpdated());
				
				System.out.println("----------------------------------------------------------------------");
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetDepartmentByName()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Department : ");
			String name = br.readLine();
			
			DepartmentService service = DepartmentServiceFactory.getInstanceDepartmentService();
			List<Department> list = service.getDepartmentByName(name);
			if(list == null || list.isEmpty())
			{
				System.out.println("Department with name : "+name+" is not present");
				return;
			}
			
			for(Department department: list)
			{
				System.out.println("Department ID      : "+department.getDeptId());
				System.out.println("Department Name    : "+department.getName());
				System.out.println("Department HOD     : "+department.getHOD());
				System.out.println("Department Contact : "+department.getContact());
				
				System.out.println("Department Created : "+department.getDataCreated());
				System.out.println("Department Updated : "+department.getLastUpdated());
				
				System.out.println("----------------------------------------------------------------------");
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetDepartmentById()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Department : ");
			Integer id = Integer.parseInt(br.readLine());
			
			DepartmentService service = DepartmentServiceFactory.getInstanceDepartmentService();
			Department department = service.getDepartmentById(id);
			if(department == null)
			{
				System.out.println("Department with ID : "+id+" is not present");
				return;
			}
			
			System.out.println("Department ID      : "+department.getDeptId());
			System.out.println("Department Name    : "+department.getName());
			System.out.println("Department HOD     : "+department.getHOD());
			System.out.println("Department Contact : "+department.getContact());
			
			System.out.println("Department Created : "+department.getDataCreated());
			System.out.println("Department Updated : "+department.getLastUpdated());
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionAddDepartment()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Department Name : ");
			String name = br.readLine();
			
			System.out.print("Enter Head of Department : ");
			String hod = br.readLine();
			
			System.out.print("Enter contact number : ");
			String contact = br.readLine();
			
			Department department = new Department();
			department.setName(name);
			department.setHOD(hod);
			department.setContact(contact);
			
			DepartmentService service = DepartmentServiceFactory.getInstanceDepartmentService();
			String status = service.addDepartment(department);
			
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionEraseStudent()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Student ID : ");
			Integer id = Integer.parseInt(br.readLine());
			
			StudentService service = StudentServiceFactory.getInstanceStudentService();
			String status = service.eraseStudent(id);
			
			System.out.println("Student is : "+status);
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionModifyStudent()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Student ID : ");
			Integer id = Integer.parseInt(br.readLine());
			
			StudentService service = StudentServiceFactory.getInstanceStudentService();
			
			Student student = service.getStudentById(id);
			
			if(student == null)
			{
				System.out.println("Student with "+id+" is not present");
				return;
			}
			System.out.println("For No Input Just Press Enter");
    	    
    	    System.out.print("Old Name : "+student.getName()+" New Name : ");
    	    String name = br.readLine();
    	    if(!name.isEmpty())
    	    {
    	    	student.setName(name);
    	    }
			
			
			
			System.out.print("Old Password : "+student.getPassword()+" New Password : ");
			String password = br.readLine();
			if(!password.isEmpty())
			{
				student.setPassword(password);
			}
			
			System.out.print("Old Address : "+student.getAddress()+" New Address : ");
			String address = br.readLine();
			if(!address.isEmpty())
			{
				student.setAddress(address);
			}
			
			System.out.print("Old Email : "+student.getEmail()+" New Email : ");
			String email = br.readLine();
			if(!email.isEmpty())
			{
				student.setEmail(email);
			}
			
			
			
			
			String status = service.modifyStudent(student);
			
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetAllStudent()
	{
		
		try
		{
			
			StudentService service = StudentServiceFactory.getInstanceStudentService();
			List<Student> list = service.getAllStudent();
			
			if(list == null || list.isEmpty())
			{
				System.out.println(RecordStatus.STUDENT_GET_FAILURE.toString());
				return;
			}
			
			for(Student student : list)
			{
				System.out.println("Student ID       : "+student.getSid());
				System.out.println("Student NAME     : "+student.getName());
				System.out.println("Student Address  : "+student.getAddress());
				System.out.println("Student Password : "+student.getPassword());
				
				System.out.println("Student Created  : "+student.getDataCreated());
				System.out.println("Student Updated  : "+student.getLastUpdated());
				
				System.out.println("---------------------------------------------------------------------------");
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetStudentByAddress()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Student Address : ");
			String address = br.readLine();
			
			StudentService service = StudentServiceFactory.getInstanceStudentService();
			List<Student> list = service.getStudentByAddress(address);
			
			if(list == null || list.isEmpty())
			{
				System.out.println(RecordStatus.STUDENT_GET_FAILURE.toString());
				return;
			}
			
			for(Student student : list)
			{
				System.out.println("Student ID       : "+student.getSid());
				System.out.println("Student NAME     : "+student.getName());
				System.out.println("Student Address  : "+student.getAddress());
				System.out.println("Student Password : "+student.getPassword());
				
				System.out.println("Student Created  : "+student.getDataCreated());
				System.out.println("Student Updated  : "+student.getLastUpdated());
				
				System.out.println("---------------------------------------------------------------------------");
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetStudentByName()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Student Name : ");
			String name = br.readLine();
			
			StudentService service = StudentServiceFactory.getInstanceStudentService();
			List<Student> list = service.getStudentByName(name);
			
			if(list == null || list.isEmpty())
			{
				System.out.println(RecordStatus.STUDENT_GET_FAILURE.toString());
				return;
			}
			
			for(Student student : list)
			{
				System.out.println("Student ID       : "+student.getSid());
				System.out.println("Student NAME     : "+student.getName());
				System.out.println("Student Address  : "+student.getAddress());
				System.out.println("Student Password : "+student.getPassword());
				
				System.out.println("Student Created  : "+student.getDataCreated());
				System.out.println("Student Updated  : "+student.getLastUpdated());
				
				System.out.println("---------------------------------------------------------------------------");
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionGetStudentById()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Student ID : ");
			Integer id = Integer.parseInt(br.readLine());
			
			StudentService service = StudentServiceFactory.getInstanceStudentService();
			Student student = service.getStudentById(id);
			
			if(student == null)
			{
				System.out.println(RecordStatus.STUDENT_SAVE_FAILURE.toString());
				return;
			}
			
			System.out.println("Student ID       : "+student.getSid());
			System.out.println("Student NAME     : "+student.getName());
			System.out.println("Student Address  : "+student.getAddress());
			System.out.println("Student Password : "+student.getPassword());
			
			System.out.println("Student Created  : "+student.getDataCreated());
			System.out.println("Student Updated  : "+student.getLastUpdated());
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void optionAddStudent()
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.print("Enter Name : ");
			String name = br.readLine();
			
			System.out.print("Enter Password : ");
			String password = br.readLine();
			
			System.out.print("Enter Address : ");
			String address = br.readLine();
			
			System.out.print("Enter Email : ");
			String email = br.readLine();
			
			Student student = new Student();
			student.setAddress(address);
			student.setEmail(email);
			student.setName(name);
			student.setPassword(password);
			
			StudentService service = StudentServiceFactory.getInstanceStudentService();
			String status = service.addStudent(student);
			
			System.out.println(status);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
