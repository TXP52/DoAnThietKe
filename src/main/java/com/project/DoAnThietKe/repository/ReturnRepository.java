package com.project.DoAnThietKe.repository;

import com.project.DoAnThietKe.entity.BillReturn;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReturnRepository extends JpaRepository<BillReturn, Long> {
}
