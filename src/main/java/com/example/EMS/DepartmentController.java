package com.example.EMS;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartemntService departemntService;
    @GetMapping
    public String listDepartments(Model model) {
        model.addAttribute("departments",
                departemntService.getAllDepartment());
        return "department-list";
    }

    @GetMapping("/add")
    public String showAddDepartmentForm(Model model) {
        model.addAttribute("department", new Department());
        return "department-form";
    }


    @PostMapping("/save")
    public String saveDepartment(@ModelAttribute Department department) {
        departemntService.saveDepartment(department);
        return "redirect:/departments";
    }


    @GetMapping("/edit/{id}")
    public String showEditDepartmentForm(@PathVariable Long id, Model model) {
        Optional<Department> department =
                departemntService.getDepartmentbyId(id);

        if (department.isPresent()) {
            model.addAttribute("department", department.get());
            return "department-form";
        }
        return "redirect:/departments";
    }

    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        departemntService.deleteDepartment(id);
        return "redirect:/departments";
    }
}
