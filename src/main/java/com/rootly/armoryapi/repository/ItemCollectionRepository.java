package com.rootly.armoryapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rootly.armoryapi.entity.Item;
import com.rootly.armoryapi.entity.ItemCollection;

public interface ItemCollectionRepository extends JpaRepository<ItemCollection, Long>{
  @Query
  ("""  
    select ic from ItemCollection ic
    where ic.member.email = :email and ic.item = :item
  """)
  Optional<ItemCollection> getCollectionByEmailAndItem(@Param("email") String email, @Param("item") Item item);
}
