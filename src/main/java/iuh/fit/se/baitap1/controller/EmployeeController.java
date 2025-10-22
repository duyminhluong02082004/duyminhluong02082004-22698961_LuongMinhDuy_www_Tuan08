package iuh.fit.se.baitap1.controller;

import iuh.fit.se.baitap1.entity.Employee;
import iuh.fit.se.baitap1.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // === Trang đăng ký ===
    @GetMapping("/")
    public String showRegistrationForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "registration";
    }

    @PostMapping("/register")
    public String registerEmployee(
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult result) {

        if (result.hasErrors()) {
            return "registration";
        }

        service.save(employee);
        return "redirect:/list";
    }

    // === Trang danh sách nhân viên ===
    @GetMapping("/list")
    public String listEmployees(Model model) {
        model.addAttribute("employees", service.getAll());
        return "employee-list";
    }

    // === Xóa nhân viên ===
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/list";
    }

    // === Hiển thị form cập nhật ===
    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Employee emp = service.getById(id);
        model.addAttribute("employee", emp);
        return "update";
    }

    // === Xử lý cập nhật ===
    @PostMapping("/update/{id}")
    public String updateEmployee(
            @PathVariable("id") Long id,
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult result) {

        if (result.hasErrors()) {
            return "update";
        }

        employee.setId(id);
        service.save(employee);
        return "redirect:/list";
    }
}
