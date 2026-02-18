package com.divesh.service;

import java.util.List;

import com.divesh.entities.Admin;

public interface AdminService 
{
	public abstract String addAdmin(Admin admin);
	public abstract Admin getAdminById(Integer id);
	public abstract List<Admin> getAdminByName(String name);
	public abstract List<Admin> getAdminByAddress(String address);
	public abstract List<Admin> fetchAll();
	public abstract String modifyAdmin(Admin admin);
	public abstract String eraseAdmin(Integer id);
	public abstract Admin getAdminByEmailPassword(String email, String password);
}
