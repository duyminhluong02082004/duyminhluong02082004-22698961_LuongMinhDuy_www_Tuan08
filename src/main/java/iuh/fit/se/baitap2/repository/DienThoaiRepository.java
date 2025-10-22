package iuh.fit.se.baitap1.repository;

import iuh.fit.se.baitap1.entity.DienThoai;
import iuh.fit.se.baitap1.entity.NhaCungCap;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DienThoaiRepository extends JpaRepository<DienThoai, Integer> {
    List<DienThoai> findByNhaCungCap(NhaCungCap ncc);
    List<DienThoai> findByTendtContainingIgnoreCase(String q);
}
