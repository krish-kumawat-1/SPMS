package com.spms.controller;

import com.spms.entity.Company;
import com.spms.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/company")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @GetMapping("/add")
    public String addCompanyPage(
            Model model){

        model.addAttribute(
                "company",
                new Company()
        );

        return "company/add-company";
    }

    @PostMapping("/save")
    public String saveCompany(
            @ModelAttribute Company company,
            Model model){

        companyService.saveCompany(company);

        model.addAttribute(
                "success",
                "Company Added Successfully"
        );

        model.addAttribute(
                "company",
                new Company()
        );

        return "company/add-company";
    }
    @GetMapping("/list")
    public String companyList(
            Model model){

        List<Company> companies =
                companyService.getAllCompanies();

        model.addAttribute(
                "companies",
                companies
        );

        return "company/company-list";
    }
    @GetMapping("/edit/{id}")
    public String editCompany(
            @PathVariable Long id,
            Model model){

        model.addAttribute(
                "company",
                companyService.getCompanyById(id)
        );

        return "company/edit-company";
    }

    @GetMapping("/delete/{id}")
    public String deleteCompany(
            @PathVariable Long id){

        companyService.deleteCompany(id);

        return "redirect:/company/list";
    }

}