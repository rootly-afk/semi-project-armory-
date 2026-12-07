package com.rootly.armoryapi.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rootly.armoryapi.entity.DrawLog;

public interface DrawLogRepository extends JpaRepository<DrawLog, Long> {
  @Query
  ("""
    select count(*) from DrawLog d
    where d.member.email = :email and d.drawnAt >= :drawDate
  """)
  long getDrawCountPerDay(@Param("email") String email,@Param("drawDate") LocalDateTime drawDate);
}
