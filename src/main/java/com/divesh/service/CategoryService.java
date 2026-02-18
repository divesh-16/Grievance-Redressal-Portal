package com.divesh.service;

import java.util.List;

import com.divesh.entities.Category;

public interface CategoryService 
{
	public abstract String addCategory(Category category);
	public abstract Category getCategoryById(Integer id);
	public abstract List<Category> getCategoryByName(String name);
	public abstract List<Category> getCategoryByDepartment(Integer deptId);
	public abstract List<Category> getAllCategory();
	public abstract String modifyCategory(Category category);
	public abstract String eraseCategory(Integer id);
}
