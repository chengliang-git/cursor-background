package com.example.eval.web;

import com.example.eval.domain.StandardCategory;
import com.example.eval.domain.StandardItem;
import com.example.eval.dto.StandardCategoryDTO;
import com.example.eval.dto.StandardItemDTO;
import com.example.eval.service.StandardService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/standards")
public class StandardController {

	private final StandardService standardService;

	public StandardController(StandardService standardService) {
		this.standardService = standardService;
	}

	// Categories
	@PostMapping("/categories")
	public ResponseEntity<StandardCategory> createCategory(@Valid @RequestBody StandardCategoryDTO dto) {
		StandardCategory saved = standardService.createCategory(dto);
		return ResponseEntity.created(URI.create("/api/standards/categories/" + saved.getId())).body(saved);
	}

	@PutMapping("/categories/{id}")
	public StandardCategory updateCategory(@PathVariable Long id, @Valid @RequestBody StandardCategoryDTO dto) {
		return standardService.updateCategory(id, dto);
	}

	@DeleteMapping("/categories/{id}")
	public void deleteCategory(@PathVariable Long id) {
		standardService.deleteCategory(id);
	}

	@GetMapping("/categories")
	public List<StandardCategory> listCategories() {
		return standardService.listCategories();
	}

	// Items
	@PostMapping("/items")
	public ResponseEntity<StandardItem> createItem(@Valid @RequestBody StandardItemDTO dto) {
		StandardItem saved = standardService.createItem(dto);
		return ResponseEntity.created(URI.create("/api/standards/items/" + saved.getId())).body(saved);
	}

	@PutMapping("/items/{id}")
	public StandardItem updateItem(@PathVariable Long id, @Valid @RequestBody StandardItemDTO dto) {
		return standardService.updateItem(id, dto);
	}

	@DeleteMapping("/items/{id}")
	public void deleteItem(@PathVariable Long id) {
		standardService.deleteItem(id);
	}

	@GetMapping("/items")
	public List<StandardItem> listItems() {
		return standardService.listItems();
	}
}

