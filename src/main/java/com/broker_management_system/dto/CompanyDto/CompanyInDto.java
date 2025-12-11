package com.broker_management_system.dto.CompanyDto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class CompanyInDto {
    private String name;
    private String address;
    private String email;
    private String phone;
}
