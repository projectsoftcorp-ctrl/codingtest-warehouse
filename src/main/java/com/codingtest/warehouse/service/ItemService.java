package com.codingtest.warehouse.service;

import java.util.List;

import com.codingtest.warehouse.dto.ItemDto;
import com.codingtest.warehouse.dto.ItemRequest;

public interface ItemService {
    ItemDto createItem(ItemRequest request);
    List<ItemDto> getAllItems();
    ItemDto getItemById(Long id);
    ItemDto updateItem(Long id, ItemRequest request);
    void deleteItem(Long id);
}
