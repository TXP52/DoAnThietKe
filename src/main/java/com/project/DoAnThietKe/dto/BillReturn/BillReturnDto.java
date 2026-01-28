package com.project.DoAnThietKe.dto.BillReturn;

import com.project.DoAnThietKe.dto.CustomerDto.CustomerDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BillReturnDto {

    private Long id;

    private String code;

    private String returnReason;

    private CustomerDto customer;

    private LocalDateTime returnDate;

    private Double returnMoney;

    private boolean isCancel;

    private int returnStatus;

}
