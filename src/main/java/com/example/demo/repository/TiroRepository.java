package com.example.demo.repository;

import com.example.demo.entity.Tiro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TiroRepository extends JpaRepository<Tiro, Long> {
}