package com.rootly.armoryapi.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rootly.armoryapi.dto.ItemListDTO;
import com.rootly.armoryapi.entity.Item;
import com.rootly.armoryapi.entity.ItemCollection;
import com.rootly.armoryapi.repository.ItemRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;


@Service 
@Transactional 
@RequiredArgsConstructor 
@Log4j2 
public class ItemServiceImpl implements ItemService {

  private final ItemRepository itemRepository;
  private final ModelMapper modelMapper;

  @Override 
  public List<ItemListDTO> getItemList(String email) {

    List<Object[]> result = itemRepository.getItemListWithCollection(email);

    List<ItemListDTO> itemList = new ArrayList<>();

    for(Object[] row : result) {
      Item item = (Item) row[0];
      ItemCollection itemCollection = (ItemCollection) row[1];
      ItemListDTO itemListDTO;

      if(itemCollection==null) {
        itemListDTO = new ItemListDTO();
        itemListDTO.setIno(item.getIno());
        itemListDTO.setCategory(item.getCategory());
        itemListDTO.setCount(0); // 안 넣어도 기본값 0이지만 의미를 확실히 하려고 작성
      }
      else {
        itemListDTO = modelMapper.map(item, ItemListDTO.class);
        itemListDTO.setCount(itemCollection.getCount());
        itemListDTO.setFirstAcquiredAt(itemCollection.getFirstAcquiredAt());
      }

      itemList.add(itemListDTO);
    }

    return itemList;
  }
}
