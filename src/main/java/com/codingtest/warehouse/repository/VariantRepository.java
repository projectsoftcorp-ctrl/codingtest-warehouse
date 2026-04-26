package com.codingtest.warehouse.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codingtest.warehouse.entity.Variant;

public interface VariantRepository extends JpaRepository<Variant, Long> {
}
