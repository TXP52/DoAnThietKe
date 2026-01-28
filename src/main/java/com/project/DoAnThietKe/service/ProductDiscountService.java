package com.project.DoAnThietKe.service;

import com.project.DoAnThietKe.dto.ProductDiscount.ProductDiscountCreateDto;
import com.project.DoAnThietKe.dto.ProductDiscount.ProductDiscountDto;
import com.project.DoAnThietKe.entity.ProductDiscount;

import java.util.List;

public interface ProductDiscountService {
    List<ProductDiscount> getAllProductDiscount();

    ProductDiscountDto updateCloseProductDiscount(Long discountId, boolean closed);

    List<ProductDiscountDto> createProductDiscountMultiple(ProductDiscountCreateDto productDiscountCreateDto);
}
