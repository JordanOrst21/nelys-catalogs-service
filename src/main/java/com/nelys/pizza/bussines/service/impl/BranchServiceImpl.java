package com.nelys.pizza.bussines.service.impl;

import com.nelys.pizza.bussines.domain.model.Branch;
import com.nelys.pizza.bussines.domain.repository.BranchRepository;
import com.nelys.pizza.bussines.dto.BranchDTO;
import com.nelys.pizza.bussines.service.IBranchService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class BranchServiceImpl implements IBranchService {

    @Inject
    BranchRepository branchRepository;

    @Transactional
    public BranchDTO save(BranchDTO dto) {
        Branch branch = new Branch();
        copyFromDto(branch, dto);
        branchRepository.save(branch); // persistir en Quarkus / Panache
        return toDto(branch);
    }

    @Transactional
    public BranchDTO update(BranchDTO dto) {
        Branch branch = branchRepository.findById(dto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Sucursal no encontrada con id " + dto.getId()));

        copyFromDto(branch, dto);
        branchRepository.save(branch);
        return toDto(branch);
    }

    @Transactional
    public void delete(Integer id) {
        if (!branchRepository.existsById(id)) {
            throw new EntityNotFoundException("Sucursal no encontrada con id " + id);
        }
        branchRepository.deleteById(id);
    }

    public List<BranchDTO> findAll() {
        return branchRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // ------------------------------
    // Mapeo DTO ↔ Entity
    // ------------------------------

    private void copyFromDto(Branch entity, BranchDTO dto) {
        entity.setName(dto.getName());
        entity.setAddress(dto.getAddress());
    }

    private BranchDTO toDto(Branch entity) {
        BranchDTO dto = new BranchDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setAddress(entity.getAddress());
        return dto;
    }
}
