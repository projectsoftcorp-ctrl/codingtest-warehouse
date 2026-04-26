package com.codingtest.warehouse.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.codingtest.warehouse.dto.VariantDto;
import com.codingtest.warehouse.dto.VariantRequest;
import com.codingtest.warehouse.service.VariantService;

@RestController
@RequestMapping("/api/variants")
public class VariantController {
    private final VariantService variantService;

    @Autowired
    public VariantController(VariantService variantService) {
        this.variantService = variantService;
    }

    // POST /api/variants/items/{itemId}
    @PostMapping("/items/{itemId}")
    public ResponseEntity<VariantDto> addVariantToItem(@PathVariable Long itemId, @Valid @RequestBody VariantRequest request) {
        VariantDto created = variantService.addVariantToItem(itemId, request);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/variants/{variantId}/stock
    @PutMapping("/{variantId}/stock")
    public ResponseEntity<VariantDto> updateStock(@PathVariable Long variantId, @RequestParam Integer stock) {
        return ResponseEntity.ok(variantService.updateStock(variantId, stock));
    }

    // POST /api/variants/{variantId}/purchase
    @PostMapping("/{variantId}/purchase")
    public ResponseEntity<VariantDto> purchaseVariant(@PathVariable Long variantId, @RequestParam Integer quantity) {
        return ResponseEntity.ok(variantService.purchaseVariant(variantId, quantity));
    }
}
