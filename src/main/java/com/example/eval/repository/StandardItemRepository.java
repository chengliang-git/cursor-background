package com.example.eval.repository;

import com.example.eval.domain.StandardCategory;
import com.example.eval.domain.StandardItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StandardItemRepository extends JpaRepository<StandardItem, Long> {
	List<StandardItem> findByCategory(StandardCategory category);
}

