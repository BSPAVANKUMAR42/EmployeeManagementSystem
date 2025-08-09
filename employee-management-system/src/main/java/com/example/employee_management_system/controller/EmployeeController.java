package com.example.employee_management_system.controller;

import com.example.employee_management_system.entity.Employee;
import com.example.employee_management_system.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/home")
    public String displayIndex(){
        return "index";
    }

    @GetMapping("/displayEmployeeForm")
    public String displayEmployeeForm(Model model){
        model.addAttribute("employee",new Employee());
        return "addemployee-form";
    }
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute Employee employee, BindingResult result, Model model) {
        Employee existingEmployeeEmail=employeeService.findEmployeeByEmail(employee.getEmail());

        if(existingEmployeeEmail!=null){
            result.rejectValue("email","email.exists","Already in Use!");
        }
        if(result.hasErrors()){
            model.addAttribute("employee",employee);
            return "addemployee-form";
        }

        employeeService.saveEmployee(employee);
        return "redirect:/employees/findallemployees";
    }


    @GetMapping("/findallemployees")
    public String findAllEmployees(Model model){
        List<Employee> employees=employeeService.getAllEmployees();
        model.addAttribute("employees",employees);
        return "viewallemployees-form";
    }

    @GetMapping("/view/{id}")
    public String viewEmployee(@PathVariable Long id,Model model){
        Employee employee=employeeService.getEmployeeById(id);
        model.addAttribute("employee",employee);
        return "employeedetails";
    }


    @GetMapping("/edit/{id}")
    public String updateEmployee(@PathVariable Long id, Model model) {
        Employee employee = employeeService.getEmployeeById(id);
        model.addAttribute("employee", employee);
        return "addemployee-form"; // Make sure this file name is correct
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return "redirect:/employees/findallemployees";
    }


}
