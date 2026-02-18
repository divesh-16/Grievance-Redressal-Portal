package com.divesh.service;

import java.util.List;

import com.divesh.dao.CategoryDao;
import com.divesh.entities.Category;
import com.divesh.factory.CategoryDaoFactory;

public class CategoryServiceImpl implements CategoryService
{

	@Override
	public String addCategory(Category category) 
	{
		category.setName(category.getName().toLowerCase());
		
		CategoryDao dao = CategoryDaoFactory.getInstanceCategoryDao();
		String status = dao.saveCategory(category);
		
		return status;
	}

	@Override
	public Category getCategoryById(Integer id) 
	{
		CategoryDao dao = CategoryDaoFactory.getInstanceCategoryDao();
		Category category = dao.fetchCategoryById(id);
		
		if(category != null)
		{
			category.setName(category.getName().toUpperCase());
		}
		
		return category;
	}

	@Override
	public List<Category> getCategoryByName(String name) 
	{
		CategoryDao dao = CategoryDaoFactory.getInstanceCategoryDao();
		List<Category> list = dao.fetchCategoryByName(name);
		return list;
	}
	
	@Override
	public List<Category> getCategoryByDepartment(Integer deptId) 
	{
		CategoryDao dao = CategoryDaoFactory.getInstanceCategoryDao();
		List<Category> list = dao.fetchCategoryByDepartment(deptId);
		return list;
	}

	@Override
	public List<Category> getAllCategory() 
	{
		CategoryDao dao = CategoryDaoFactory.getInstanceCategoryDao();
		List<Category> list = dao.fetchAll();
		return list;
	}

	@Override
	public String modifyCategory(Category category) 
	{
		if(category != null)
		{
			category.setName(category.getName().toLowerCase());
		}
		CategoryDao dao = CategoryDaoFactory.getInstanceCategoryDao();
		String status = dao.modify(category);
		
		return status;
	}

	@Override
	public String eraseCategory(Integer id) 
	{
		CategoryDao dao = CategoryDaoFactory.getInstanceCategoryDao();
		String status = dao.erase(id);
		return status;
	}

	

}
