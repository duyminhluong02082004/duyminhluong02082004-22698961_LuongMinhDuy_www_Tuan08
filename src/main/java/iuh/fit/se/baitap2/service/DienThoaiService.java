package iuh.fit.se.baitap1.service;

import iuh.fit.se.baitap1.entity.DienThoai;
import iuh.fit.se.baitap1.entity.NhaCungCap;
import iuh.fit.se.baitap1.repository.DienThoaiRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class DienThoaiService {
    @Autowired
    private DienThoaiRepository repo;

    public List<DienThoai> findAll() { return repo.findAll(); }
    public List<DienThoai> findByNCC(NhaCungCap ncc) { return repo.findByNhaCungCap(ncc); }
    public List<DienThoai> searchByName(String q) { return repo.findByTendtContainingIgnoreCase(q); }
    public DienThoai save(DienThoai d) { return repo.save(d); }
    public void deleteById(Integer id) { repo.deleteById(id); }
    public DienThoai findById(Integer id) { return repo.findById(id).orElse(null); }
}
