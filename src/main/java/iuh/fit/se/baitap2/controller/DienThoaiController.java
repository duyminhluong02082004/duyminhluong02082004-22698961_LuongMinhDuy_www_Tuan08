package iuh.fit.se.baitap1.controller;

import iuh.fit.se.baitap1.entity.DienThoai;
import iuh.fit.se.baitap1.entity.NhaCungCap;
import iuh.fit.se.baitap1.service.DienThoaiService;
import iuh.fit.se.baitap1.service.NhaCungCapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.BindingResult;
import org.springframework.web.multipart.MultipartFile;
import jakarta.validation.Valid;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/product")
public class DienThoaiController {

    @Autowired
    private DienThoaiService dienThoaiService;

    @Autowired
    private NhaCungCapService nccService;

    @Value("${file.upload-dir}")
    private String uploadDir;

    @GetMapping("/list")
    public String list(Model model, @RequestParam(required = false) Integer mancc,
                       @RequestParam(required = false) String q) {
        List<NhaCungCap> nccs = nccService.findAll();
        model.addAttribute("nccs", nccs);

        List<DienThoai> list;
        if (mancc != null) {
            NhaCungCap sel = nccService.findById(mancc);
            list = dienThoaiService.findByNCC(sel);
        } else if (q != null && !q.isBlank()) {
            list = dienThoaiService.searchByName(q);
        } else {
            list = dienThoaiService.findAll();
        }
        model.addAttribute("products", list);
        return "product-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dienthoai", new DienThoai());
        model.addAttribute("nccs", nccService.findAll());
        return "product-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("dienthoai") DienThoai dt,
                       BindingResult br,
                       @RequestParam("imageFile") MultipartFile imageFile,
                       Model model) throws IOException {
        if (br.hasErrors()) {
            model.addAttribute("nccs", nccService.findAll());
            return "product-form";
        }

        // Xử lý upload file (lưu filename vào dt.hinhanh)
        if (imageFile != null && !imageFile.isEmpty()) {
            String original = imageFile.getOriginalFilename();
            String ext = "";
            int i = original.lastIndexOf('.');
            if (i > 0) ext = original.substring(i);
            String newName = UUID.randomUUID().toString() + ext;

            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);
            Files.copy(imageFile.getInputStream(), uploadPath.resolve(newName), StandardCopyOption.REPLACE_EXISTING);
            dt.setHinhanh(newName);
        }

        dienThoaiService.save(dt);
        return "redirect:/product/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        dienThoaiService.deleteById(id);
        return "redirect:/product/list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        DienThoai dt = dienThoaiService.findById(id);
        model.addAttribute("dienthoai", dt);
        model.addAttribute("nccs", nccService.findAll());
        return "product-form";
    }
}
