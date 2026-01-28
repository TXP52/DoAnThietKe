package com.project.DoAnThietKe.service;

import com.project.DoAnThietKe.dto.AddressShipping.AddressShippingDto;
import com.project.DoAnThietKe.dto.AddressShipping.AddressShippingDtoAdmin;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AddressShippingService {
    List<AddressShippingDto> getAddressShippingByAccountId();
    AddressShippingDto saveAddressShippingUser(AddressShippingDto addressShippingDto);

    AddressShippingDto saveAddressShippingAdmin(AddressShippingDtoAdmin addressShippingDto);

    void deleteAddressShipping(Long id);
}
