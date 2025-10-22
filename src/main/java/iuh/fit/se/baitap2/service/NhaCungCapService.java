package iuh.fit.se.baitap1.service;

import iuh.fit.se.baitap1.entity.NhaCungCap;
import iuh.fit.se.baitap1.repository.NhaCungCapRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class NhaCungCapService {
    @Autowired
    private NhaCungCapRepository repo;
    public List<NhaCungCap> findAll() { return repo.findAll(); }
    public NhaCungCap findById(Integer id) { return repo.findById(id).orElse(null); }
}
