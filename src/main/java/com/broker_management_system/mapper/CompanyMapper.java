package com.broker_management_system.mapper;

import com.broker_management_system.dto.CompanyDto.CompanyInDto;
import com.broker_management_system.dto.CompanyDto.CompanyOutDto;
import com.broker_management_system.model.Company;
import org.springframework.stereotype.Service;

@Service
public class CompanyMapper {
    public Company toEntity(CompanyInDto dto){
        return Company.builder()
                .name(dto.getName())
                .address(dto.getAddress())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .build();
    }
    public CompanyOutDto toDto(Company company){
        CompanyOutDto dto = new CompanyOutDto();
        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setAddress(company.getAddress());
        dto.setEmail(company.getEmail());
        dto.setPhone(company.getPhone());
        return dto;
    }
}
