package controller;

import dto.EmployeeDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import repository.DepartmentRepository;
import service.EmployeeService;

import java.io.IOException;

@Controller
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    private final DepartmentRepository departmentRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("employees", employeeService.findAll());
        return "add";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("employee", new EmployeeDTO());
        model.addAttribute("departments", departmentRepository.findAll());
        return "employee/add";
    }

    @PostMapping("/add")
    public String save(@ModelAttribute("employee") EmployeeDTO dto,
                       @RequestParam("file") MultipartFile file) throws IOException {

        employeeService.save(dto, file);
        return "redirect:/employees";
    }
}