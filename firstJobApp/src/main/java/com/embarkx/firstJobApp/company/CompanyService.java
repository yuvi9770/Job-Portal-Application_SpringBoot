package com.embarkx.firstJobApp.company;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {
    CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    // get/company
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    // post/company
    public void addCompany(Company c) {
        companyRepository.save(c);
    }

    // get/company/{id}
    public Company getCompanyById(Long id) {
        return companyRepository.findById(id).orElse(null);
    }

    // delete/company/{id}
    public boolean deleteCompanyById(Long id) {
        if (companyRepository.existsById(id)) {
            companyRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // put/company/{id}
    public boolean updateCompanyById(Long id, Company c) {
        Optional<Company> companyOptional = companyRepository.findById(id);
        if(companyOptional.isPresent()){
            Company cmp = companyOptional.get();
            cmp.setName(c.getName());
            cmp.setDescription(c.getDescription());
            cmp.setJobs(c.getJobs());
            companyRepository.save(cmp);
            return true;
        }

        return false;
    }
}