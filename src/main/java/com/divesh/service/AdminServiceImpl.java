package com.divesh.service;

import java.util.List;

import com.divesh.constants.RecordStatus;
import com.divesh.dao.AdminDao;
import com.divesh.entities.Admin;
import com.divesh.factory.AdminDaoFactory;

public class AdminServiceImpl implements AdminService
{

	@Override
	public String addAdmin(Admin admin) 
	{
		if(admin != null)
		{
			admin.setName(admin.getName().toLowerCase());
			admin.setAddress(admin.getAddress().toLowerCase());
			
			AdminDao dao = AdminDaoFactory.getInstanceAdminDao();
			String status = dao.saveAdmin(admin);
			return status;
		}
		
		return RecordStatus.ADMIN_SAVE_FAILURE.toString();
	}

	@Override
	public Admin getAdminById(Integer id) 
	{
		AdminDao dao = AdminDaoFactory.getInstanceAdminDao();
		Admin admin = dao.fetchAdminById(id);
		
		if(admin != null)
		{
			admin.setName(admin.getName().toUpperCase());
			admin.setAddress(admin.getAddress().toUpperCase());
		}
		
		return admin;
	}

	@Override
	public List<Admin> getAdminByName(String name) 
	{
		AdminDao dao = AdminDaoFactory.getInstanceAdminDao();
		List<Admin> list = dao.fetchAdminByName(name);
		
		if(list != null && !list.isEmpty())
		{
			for(Admin admin : list)
			{
				admin.setName(admin.getName().toUpperCase());
				admin.setAddress(admin.getAddress().toUpperCase());
			}
		}
		
		return list;
	}

	@Override
	public List<Admin> getAdminByAddress(String address) 
	{
		AdminDao dao = AdminDaoFactory.getInstanceAdminDao();
		List<Admin> list = dao.fetchAdminByAddress(address);
		
		if(list != null && !list.isEmpty())
		{
			for(Admin admin : list)
			{
				admin.setName(admin.getName().toUpperCase());
				admin.setAddress(admin.getAddress().toUpperCase());
			}
		}
		
		return list;
	}

	@Override
	public List<Admin> fetchAll() 
	{
		AdminDao dao = AdminDaoFactory.getInstanceAdminDao();
		List<Admin> list = dao.fetchAll();
		
		if(list != null && !list.isEmpty())
		{
			for(Admin admin : list)
			{
				admin.setName(admin.getName().toUpperCase());
				admin.setAddress(admin.getAddress().toUpperCase());
			}
		}
		
		return list;
	}

	@Override
	public String modifyAdmin(Admin admin) 
	{
		if(admin != null)
		{
			admin.setName(admin.getName().toLowerCase());
			admin.setAddress(admin.getAddress().toLowerCase());
			
			AdminDao dao = AdminDaoFactory.getInstanceAdminDao();
			String status = dao.modify(admin);
			return status;
		}
		
		return RecordStatus.ADMIN_UPDATE_FAILURE.toString();
	}

	@Override
	public String eraseAdmin(Integer id) 
	{
		AdminDao dao = AdminDaoFactory.getInstanceAdminDao();
		String status = dao.erase(id);
		return status;
	}

	@Override
	public Admin getAdminByEmailPassword(String email, String password) 
	{
		AdminDao dao = AdminDaoFactory.getInstanceAdminDao();
		Admin admin = dao.fetchAdminByEmailPassword(email, password);
		
		if(admin != null)
		{
			admin.setName(admin.getName().toUpperCase());
			admin.setAddress(admin.getAddress().toUpperCase());
		}
		
		return admin;
		
	}

}
