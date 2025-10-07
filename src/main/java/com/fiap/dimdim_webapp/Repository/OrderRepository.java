package com.fiap.dimdim_webapp.Repository;

import com.fiap.dimdim_webapp.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> { }
