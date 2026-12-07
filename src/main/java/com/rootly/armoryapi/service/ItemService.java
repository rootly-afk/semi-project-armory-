package com.rootly.armoryapi.service;

import java.util.List;

import com.rootly.armoryapi.dto.ItemListDTO;

public interface ItemService {
  List<ItemListDTO> getItemList(String email);  
}
