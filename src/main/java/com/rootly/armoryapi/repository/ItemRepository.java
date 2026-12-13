package com.rootly.armoryapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rootly.armoryapi.entity.Grade;
import com.rootly.armoryapi.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Long>{
  @Query ("""
    select i, ic from Item i
    left join ItemCollection ic on i = ic.item and ic.member.email = :email
    order by i.ino
  """)
  List<Object[]> getItemListWithCollection(@Param("email") String email);
  
  @Query("select i from Item i where i.grade = :grade order by i.ino")
  List<Item> getItemListByGrade(@Param("grade") Grade grade);
}
