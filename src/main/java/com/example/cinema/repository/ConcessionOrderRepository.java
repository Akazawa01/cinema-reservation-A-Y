package com.example.cinema.repository;

import com.example.cinema.domain.ConcessionOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConcessionOrderRepository extends JpaRepository<ConcessionOrder, Long> {
}
