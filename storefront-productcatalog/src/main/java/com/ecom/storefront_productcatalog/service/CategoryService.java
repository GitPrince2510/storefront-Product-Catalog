package com.ecom.storefront_productcatalog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecom.storefront_productcatalog.model.Category;
import com.ecom.storefront_productcatalog.repository.CategoryRepository;

@Service
public class CategoryService {
	
	private final CategoryRepository categoryRepository;
	
	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}
	
	public List<Category> getAllCategory() {
		return categoryRepository.findAll();
	}

}
