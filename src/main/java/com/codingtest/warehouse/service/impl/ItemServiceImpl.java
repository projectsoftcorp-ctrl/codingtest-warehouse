package com.codingtest.warehouse.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codingtest.warehouse.dto.ItemDto;
import com.codingtest.warehouse.dto.ItemRequest;
import com.codingtest.warehouse.dto.VariantDto;
import com.codingtest.warehouse.entity.Item;
import com.codingtest.warehouse.repository.ItemRepository;
import com.codingtest.warehouse.service.ItemService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemServiceImpl implements ItemService {
    @Autowired
    private ItemRepository itemRepository;

    @Override
    public ItemDto createItem(ItemRequest request) {
        Item item = new Item();
        item.setName(request.getName());
        item.setDescription(request.getDescription());
        item = itemRepository.save(item);
        return toDto(item);
    }

    @Override
    public List<ItemDto> getAllItems() {
        return itemRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public ItemDto getItemById(Long id) {
        return itemRepository.findById(id).map(this::toDto).orElseThrow(() -> new RuntimeException("Item not found"));
    }

    @Override
    public ItemDto updateItem(Long id, ItemRequest request) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new RuntimeException("Item not found"));
        item.setName(request.getName());
        item.setDescription(request.getDescription());
        item = itemRepository.save(item);
        return toDto(item);
    }

    @Override
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }

    private ItemDto toDto(Item item) {
        ItemDto dto = new ItemDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        if (item.getVariants() != null) {
            dto.setVariants(item.getVariants().stream().map(variant -> {
                VariantDto vDto = new VariantDto();
                vDto.setId(variant.getId());
                vDto.setName(variant.getName());
                vDto.setPrice(variant.getPrice());
                vDto.setStock(variant.getStock());
                return vDto;
            }).collect(Collectors.toList()));
        }
        return dto;
    }
}
