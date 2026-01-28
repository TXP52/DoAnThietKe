package com.project.DoAnThietKe.service;


import com.project.DoAnThietKe.dto.BillReturn.BillReturnCreateDto;
import com.project.DoAnThietKe.dto.BillReturn.BillReturnDetailDto;
import com.project.DoAnThietKe.dto.BillReturn.BillReturnDto;
import com.project.DoAnThietKe.dto.BillReturn.SearchBillReturnDto;

import java.util.List;

public interface BillReturnService {
    List<BillReturnDto> getAllBillReturns(SearchBillReturnDto searchBillReturnDto);

    BillReturnDto createBillReturn(BillReturnCreateDto billReturnCreateDto);

    BillReturnDetailDto getBillReturnDetailById(Long id);
    BillReturnDetailDto getBillReturnDetailByCode(String code);

    String generateHtmlContent(Long billReturnId);

    BillReturnDto updateStatus(Long id, int returnStatus);
}
