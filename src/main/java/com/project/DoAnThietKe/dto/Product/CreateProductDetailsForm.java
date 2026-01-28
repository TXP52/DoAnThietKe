package com.project.DoAnThietKe.dto.Product;

import com.project.DoAnThietKe.entity.ProductDetail;
import lombok.Data;

import java.util.List;

@Data
public class CreateProductDetailsForm {
    private List<ProductDetail> productDetailList;
}
