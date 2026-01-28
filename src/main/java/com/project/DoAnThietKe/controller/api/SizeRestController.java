package com.project.DoAnThietKe.controller.api;


import com.project.DoAnThietKe.dto.Size.SizeDto;
import com.project.DoAnThietKe.entity.Size;
import com.project.DoAnThietKe.exception.NotFoundException;
import com.project.DoAnThietKe.service.SizeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SizeRestController {
    private final SizeService sizeService;

    public SizeRestController(SizeService sizeService) {
        this.sizeService = sizeService;
    }

    @GetMapping("/sizes/{productId}/product")
    public List<Size> getColorsByProductId(@PathVariable Long productId) throws NotFoundException {
        return sizeService.getSizesByProductId(productId);
    }

    @GetMapping("/sizes/{productId}/product/{colorId}/color")
    public List<Size> getSizesByProductIdAndColorId(@PathVariable Long productId, @PathVariable Long colorId) throws NotFoundException {
        return sizeService.getSizesByProductIdAndColorId(productId, colorId);
    }

    @PostMapping("/api/size")
    public SizeDto createSizeApi(@RequestBody SizeDto sizeDto) {
        return sizeService.createSizeApi(sizeDto);
    }
}
