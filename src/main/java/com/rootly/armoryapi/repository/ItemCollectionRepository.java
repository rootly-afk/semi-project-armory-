package com.rootly.armoryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rootly.armoryapi.entity.ItemCollection;

public interface ItemCollectionRepository extends JpaRepository<ItemCollection, Long>{
  
}
