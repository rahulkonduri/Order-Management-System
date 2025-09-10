package com.oms.ordermanagementsystem.service;

import com.oms.ordermanagementsystem.dto.CustomerDto;
import com.oms.ordermanagementsystem.entity.Customer;
import com.oms.ordermanagementsystem.mapper.CustomerMapper;
import com.oms.ordermanagementsystem.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public CustomerDto create(CustomerDto dto) {
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    public CustomerDto getById(Long id) {
        return repository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public List<CustomerDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    public CustomerDto update(Long id, CustomerDto dto) {
        Customer existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        existing.setFullName(dto.fullName());
        existing.setEmail(dto.email());
        existing.setPhoneNumber(dto.phoneNumber());
        return mapper.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

