package com.bankaiii.H_ecom.Repo;

import com.bankaiii.H_ecom.Entity.Prod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProdRepo extends JpaRepository<Prod, Integer> {

    @Query("SELECT p FROM Prod p WHERE " +
            "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.brand.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.category.name) LIKE LOWER(CONCAT('%', :keyword , '%'))")
    List<Prod> searchProducts(String keyword);
}
