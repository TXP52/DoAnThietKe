package com.project.DoAnThietKe.service;

import com.project.DoAnThietKe.dto.Product.ProductDetailDto;
import com.project.DoAnThietKe.entity.ProductDetail;
import javassist.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductDetailService {
    ProductDetail save(ProductDetail productDetail);

    ProductDetail getProductDetailByProductCode(String code) throws NotFoundException;

    List<ProductDetailDto> getByProductId(Long id) throws com.project.DoAnThietKe.exception.NotFoundException;
}
