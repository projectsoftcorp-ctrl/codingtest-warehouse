package com.codingtest.warehouse.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.codingtest.warehouse.dto.VariantDto;
import com.codingtest.warehouse.dto.VariantRequest;
import com.codingtest.warehouse.entity.Item;
import com.codingtest.warehouse.entity.Variant;
import com.codingtest.warehouse.repository.ItemRepository;
import com.codingtest.warehouse.repository.VariantRepository;
import com.codingtest.warehouse.service.VariantService;

@Service
public class VariantServiceImpl implements VariantService {
    @Autowired
    private VariantRepository variantRepository;
    @Autowired
    private ItemRepository itemRepository;

    @Override
    @Transactional
    public VariantDto addVariantToItem(Long itemId, VariantRequest request) {
        Item item = itemRepository.findById(itemId).orElseThrow(() -> new RuntimeException("Item not found"));
        Variant variant = new Variant();
        variant.setName(request.getName());
        variant.setPrice(request.getPrice());
        variant.setStock(request.getStock());
        variant.setItem(item);
        variant = variantRepository.save(variant);
        return toDto(variant);
    }

    @Override
    @Transactional
    public VariantDto updateStock(Long variantId, Integer stock) {
        if (stock < 0) throw new RuntimeException("Stock cannot be negative");
        Variant variant = variantRepository.findById(variantId).orElseThrow(() -> new RuntimeException("Variant not found"));
        variant.setStock(stock);
        variant = variantRepository.save(variant);
        return toDto(variant);
    }

    @Override
    @Transactional
    public VariantDto purchaseVariant(Long variantId, Integer quantity) {
        Variant variant = variantRepository.findById(variantId)
            .orElseThrow(() -> new RuntimeException("Variant not found"));
        if (variant.getStock() == 0) {
            throw new RuntimeException("Stock is 0, cannot purchase");
        }
        if (quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than 0");
        }
        if (variant.getStock() < quantity) {
            throw new RuntimeException("Not enough stock");
        }
        variant.setStock(variant.getStock() - quantity);
        variant = variantRepository.save(variant);
        return toDto(variant);
    }

    private VariantDto toDto(Variant variant) {
        VariantDto dto = new VariantDto();
        dto.setId(variant.getId());
        dto.setName(variant.getName());
        dto.setPrice(variant.getPrice());
        dto.setStock(variant.getStock());
        return dto;
    }
}
