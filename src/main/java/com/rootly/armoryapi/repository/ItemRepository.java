package com.rootly.armoryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rootly.armoryapi.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Long>{
  
}
