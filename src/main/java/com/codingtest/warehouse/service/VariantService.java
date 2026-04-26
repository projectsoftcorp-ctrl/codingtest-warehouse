package com.codingtest.warehouse.service;

import com.codingtest.warehouse.dto.VariantDto;
import com.codingtest.warehouse.dto.VariantRequest;

public interface VariantService {
    VariantDto addVariantToItem(Long itemId, VariantRequest request);
    VariantDto updateStock(Long variantId, Integer stock);
    VariantDto purchaseVariant(Long variantId, Integer quantity);
}
