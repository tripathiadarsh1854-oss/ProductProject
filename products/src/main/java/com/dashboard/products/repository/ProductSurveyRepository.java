package com.dashboard.products.repository;

import com.dashboard.products.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductSurveyRepository extends JpaRepository<Product, Long> {
}
