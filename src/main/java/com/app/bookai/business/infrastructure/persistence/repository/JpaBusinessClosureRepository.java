package com.app.bookai.business.infrastructure.persistence.repository;

import com.app.bookai.business.infrastructure.persistence.entity.BusinessClosureEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface JpaBusinessClosureRepository extends JpaRepository<BusinessClosureEntity, Long> {
    boolean existsByDate(LocalDate date);
}
