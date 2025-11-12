package com.bankaiii.H_ecom.Repo;

import com.bankaiii.H_ecom.Entity.Brand;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BrandRepo extends JpaRepository<Brand, Integer> {
}
