package com.project.DoAnThietKe.repository;

import com.project.DoAnThietKe.entity.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, Long> {
}