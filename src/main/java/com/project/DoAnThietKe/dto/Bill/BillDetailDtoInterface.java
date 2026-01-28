package com.project.DoAnThietKe.dto.Bill;

import com.project.DoAnThietKe.entity.enumClass.BillStatus;
import com.project.DoAnThietKe.entity.enumClass.InvoiceType;

import java.time.LocalDateTime;

public interface BillDetailDtoInterface {
    String getMaDonHang();

    String getMaDinhDanh();
    String getDiaChi();

    Double getTongTien();

    Double getTienKhuyenMai();

    String getTenKhachHang();

    String getSoDienThoai();

    String getEmail();

    BillStatus getTrangThaiDonHang();

    String getPhuongThucThanhToan();

    String getMaGiaoDich();

    InvoiceType getLoaiHoaDon();

    String getVoucherName();

    LocalDateTime getCreatedDate();
}
