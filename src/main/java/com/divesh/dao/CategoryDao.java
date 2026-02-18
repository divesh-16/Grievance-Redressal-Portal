package com.divesh.dao;

import java.util.List;

import com.divesh.entities.Category;

public interface CategoryDao 
{
	public abstract String saveCategory(Category category);
	public abstract Category fetchCategoryById(Integer id);
	public abstract List<Category> fetchCategoryByName(String name);
	public abstract List<Category> fetchCategoryByDepartment(Integer deptId);
	public abstract List<Category> fetchAll();
	public abstract String modify(Category category);
	public abstract String erase(Integer id);
	
}
