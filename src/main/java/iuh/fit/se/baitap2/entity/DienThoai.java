package iuh.fit.se.baitap1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
 
@Entity
@Table(name = "dienthoai")
public class DienThoai {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer madt;

    @NotBlank(message = "Tên điện thoại bắt buộc")
    private String tendt;

    @NotNull
    @Min(value = 1900, message = "Năm sản xuất không hợp lệ")
    @Max(value = 2100, message = "Năm sản xuất không hợp lệ")
    private Integer namsanxuat;

    @NotBlank
    @Size(max = 255, message = "Thông tin cấu hình không quá 255 ký tự")
    private String cauhinh;

    // quan hệ với NhaCungCap
    @ManyToOne
    @JoinColumn(name = "mancc")
    private NhaCungCap nhaCungCap;

    // tên file ảnh
    private String hinhanh;

    public DienThoai() {}

    // getters and setters
    public Integer getMadt() { return madt; }
    public void setMadt(Integer madt) { this.madt = madt; }

    public String getTendt() { return tendt; }
    public void setTendt(String tendt) { this.tendt = tendt; }

    public Integer getNamsanxuat() { return namsanxuat; }
    public void setNamsanxuat(Integer namsanxuat) { this.namsanxuat = namsanxuat; }

    public String getCauhinh() { return cauhinh; }
    public void setCauhinh(String cauhinh) { this.cauhinh = cauhinh; }

    public NhaCungCap getNhaCungCap() { return nhaCungCap; }
    public void setNhaCungCap(NhaCungCap nhaCungCap) { this.nhaCungCap = nhaCungCap; }

    public String getHinhanh() { return hinhanh; }
    public void setHinhanh(String hinhanh) { this.hinhanh = hinhanh; }
}
