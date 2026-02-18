package com.divesh.dao;

import java.util.List;

import com.divesh.entities.Admin;

public interface AdminDao 
{
	public abstract String saveAdmin(Admin admin);
	public abstract Admin fetchAdminById(Integer id);
	public abstract List<Admin> fetchAdminByName(String name);
	public abstract List<Admin> fetchAdminByAddress(String address);
	public abstract List<Admin> fetchAll();
	public abstract String modify(Admin admin);
	public abstract String erase(Integer id);
	public abstract Admin fetchAdminByEmailPassword(String email, String password);
	
}
