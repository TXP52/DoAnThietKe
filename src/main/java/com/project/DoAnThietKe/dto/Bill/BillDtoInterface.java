package com.project.DoAnThietKe.dto.Bill;

import com.project.DoAnThietKe.entity.enumClass.BillStatus;
import com.project.DoAnThietKe.entity.enumClass.InvoiceType;

import java.time.LocalDateTime;

public interface BillDtoInterface {
    Long getMaHoaDon();
    String getMaDinhDanh();
    String getHoVaTen();
    String getSoDienThoai();
    LocalDateTime getNgayTao();
    Double getTongTien();
    BillStatus getTrangThai();
    InvoiceType getLoaiDon();
    String getHinhThucThanhToan();

    String getMaGiaoDich();
    String getMaDoiTra();
}
