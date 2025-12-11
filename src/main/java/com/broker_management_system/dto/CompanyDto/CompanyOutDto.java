package com.broker_management_system.dto.CompanyDto;

import lombok.Data;

@Data
public class CompanyOutDto {
    private Long id;
    private String name;
    private String address;
    private String email;
    private String phone;
}
