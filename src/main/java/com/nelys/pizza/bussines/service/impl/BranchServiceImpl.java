package com.nelys.pizza.bussines.service.impl;

import com.nelys.pizza.bussines.domain.model.Branch;
import com.nelys.pizza.bussines.domain.repository.BranchRepository;
import com.nelys.pizza.bussines.dto.BranchDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class BranchServiceImpl {

    @Inject
    BranchRepository branchRepository;

    // Obtener todas las sucursales
    public List<BranchDTO> findAll() {
        return branchRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private BranchDTO toDto(Branch entity){
        BranchDTO dto = new BranchDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setAddress(entity.getAddress());
        return dto;
    }
}
