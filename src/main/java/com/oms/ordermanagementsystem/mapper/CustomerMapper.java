package com.oms.ordermanagementsystem.mapper;

import com.oms.ordermanagementsystem.dto.CustomerDto;
import com.oms.ordermanagementsystem.entity.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto toDto(Customer entity);
    Customer toEntity(CustomerDto dto);
}

