package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import com.examly.springapp.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
    List<Product> findByProductName(String name);
    @Query("Select p from Product p where p.category.categoryName =:categoryName")
    List<Product> findByCategoryName(@Param("categoryName") String categoryName);
}
