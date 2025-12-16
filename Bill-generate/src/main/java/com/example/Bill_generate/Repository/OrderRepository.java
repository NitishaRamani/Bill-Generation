package com.example.Bill_generate.Repository;

import com.example.Bill_generate.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
