package com.broker_management_system.service;

import com.broker_management_system.dto.CompanyDto.CompanyInDto;
import com.broker_management_system.dto.CompanyDto.CompanyOutDto;
import com.broker_management_system.mapper.CompanyMapper;
import com.broker_management_system.model.Company;
import com.broker_management_system.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompanyService {
    private final CompanyRepository companyRepo;
    private final CompanyMapper mapper;

    public CompanyOutDto addCompany(CompanyInDto dto){
        Company company = mapper.toEntity(dto);
        companyRepo.save(company);
        return mapper.toDto(company);
    }

    public List<CompanyOutDto> getAllStores(){
        return companyRepo.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}
