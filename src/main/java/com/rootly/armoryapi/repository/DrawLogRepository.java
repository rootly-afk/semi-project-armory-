package com.rootly.armoryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rootly.armoryapi.entity.DrawLog;

public interface DrawLogRepository extends JpaRepository<DrawLog, Long> {
  
}
