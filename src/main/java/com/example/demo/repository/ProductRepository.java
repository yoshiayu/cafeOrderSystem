package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Product;
import com.example.demo.type.ProductCategory;

public interface ProductRepository
		extends JpaRepository<Product, Long> {

	List<Product> findAllByOrderByIdAsc();

	List<Product> findByActiveTrueOrderByIdAsc();

	List<Product> findByCategoryAndActiveTrueOrderByIdAsc(
			ProductCategory category);

	long countByActiveTrue();

	boolean existsByName(String name);

	boolean existsByNameAndIdNot(String name, Long id);
}
