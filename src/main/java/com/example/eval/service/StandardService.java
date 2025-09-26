package com.example.eval.service;

import com.example.eval.domain.StandardCategory;
import com.example.eval.domain.StandardItem;
import com.example.eval.dto.StandardCategoryDTO;
import com.example.eval.dto.StandardItemDTO;
import com.example.eval.repository.StandardCategoryRepository;
import com.example.eval.repository.StandardItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StandardService {

	private final StandardCategoryRepository categoryRepository;
	private final StandardItemRepository itemRepository;

	public StandardService(StandardCategoryRepository categoryRepository, StandardItemRepository itemRepository) {
		this.categoryRepository = categoryRepository;
		this.itemRepository = itemRepository;
	}

	public StandardCategory createCategory(StandardCategoryDTO dto) {
		StandardCategory c = new StandardCategory();
		c.setName(dto.getName());
		c.setDescription(dto.getDescription());
		return categoryRepository.save(c);
	}

	public StandardCategory updateCategory(Long id, StandardCategoryDTO dto) {
		StandardCategory c = categoryRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Category not found"));
		c.setName(dto.getName());
		c.setDescription(dto.getDescription());
		return categoryRepository.save(c);
	}

	public void deleteCategory(Long id) {
		categoryRepository.deleteById(id);
	}

	@Transactional(readOnly = true)
	public List<StandardCategory> listCategories() {
		return categoryRepository.findAll();
	}

	public StandardItem createItem(StandardItemDTO dto) {
		StandardCategory cat = categoryRepository.findById(dto.getCategoryId())
				.orElseThrow(() -> new IllegalArgumentException("Category not found"));
		StandardItem i = new StandardItem();
		i.setCategory(cat);
		i.setContent(dto.getContent());
		i.setReferenceValue(dto.getReferenceValue());
		return itemRepository.save(i);
	}

	public StandardItem updateItem(Long id, StandardItemDTO dto) {
		StandardItem i = itemRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Item not found"));
		StandardCategory cat = categoryRepository.findById(dto.getCategoryId())
				.orElseThrow(() -> new IllegalArgumentException("Category not found"));
		i.setCategory(cat);
		i.setContent(dto.getContent());
		i.setReferenceValue(dto.getReferenceValue());
		return itemRepository.save(i);
	}

	public void deleteItem(Long id) {
		itemRepository.deleteById(id);
	}

	@Transactional(readOnly = true)
	public List<StandardItem> listItems() {
		return itemRepository.findAll();
	}
}

