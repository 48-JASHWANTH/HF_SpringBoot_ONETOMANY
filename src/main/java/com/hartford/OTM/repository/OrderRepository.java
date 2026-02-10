package com.hartford.OTM.repository;

import com.hartford.OTM.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
