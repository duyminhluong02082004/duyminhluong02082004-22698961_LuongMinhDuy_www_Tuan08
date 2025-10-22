package iuh.fit.se.baitap1.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "nhacungcap")
public class NhaCungCap {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer mancc;

    private String tenncc;
    private String diachi;
    private String sodienthoai;

    // mapped by dienThoai.mancc
    @OneToMany(mappedBy = "nhaCungCap", cascade = CascadeType.ALL)
    private List<DienThoai> dienThoais;

    public NhaCungCap() {}

    public Integer getMancc() { return mancc; }
    public void setMancc(Integer mancc) { this.mancc = mancc; }

    public String getTenncc() { return tenncc; }
    public void setTenncc(String tenncc) { this.tenncc = tenncc; }

    public String getDiachi() { return diachi; }
    public void setDiachi(String diachi) { this.diachi = diachi; }

    public String getSodienthoai() { return sodienthoai; }
    public void setSodienthoai(String sodienthoai) { this.sodienthoai = sodienthoai; }

    public List<DienThoai> getDienThoais() { return dienThoais; }
    public void setDienThoais(List<DienThoai> dienThoais) { this.dienThoais = dienThoais; }
}
