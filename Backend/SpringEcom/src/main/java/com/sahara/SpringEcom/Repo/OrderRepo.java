package com.sahara.SpringEcom.Repo;

import com.sahara.SpringEcom.Entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepo extends JpaRepository<Orders, Long> {
    Optional<Orders> findByOrderId(String orderId);
}
