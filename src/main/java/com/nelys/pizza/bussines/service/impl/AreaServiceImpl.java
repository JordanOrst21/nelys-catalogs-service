package com.nelys.pizza.bussines.service.impl;

import com.nelys.pizza.bussines.domain.model.Area;
import com.nelys.pizza.bussines.domain.repository.AreaRepository;
import com.nelys.pizza.bussines.dto.AreaDTO;
import com.nelys.pizza.bussines.service.IAreaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class AreaServiceImpl implements IAreaService {

    @Inject
    AreaRepository areaRepository;

    @Transactional
    public AreaDTO save(AreaDTO dto) {
        Area area = new Area();
        copyFromDto(area, dto);
        areaRepository.save(area); // persistir en Quarkus / Panache
        return toDto(area);
    }

    @Transactional
    public AreaDTO update(AreaDTO dto) {
        Area area = areaRepository.findById(dto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Área no encontrada con id " + dto.getId()));

        copyFromDto(area, dto);
        areaRepository.save(area);
        return toDto(area);
    }

    @Transactional
    public void delete(Integer id) {
        if (!areaRepository.existsById(id)) {
            throw new EntityNotFoundException("Área no encontrada con id " + id);
        }
        areaRepository.deleteById(id);
    }

    public List<AreaDTO> findAll() {
        return areaRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // ------------------------------
    // Mapeo DTO ↔ Entity
    // ------------------------------

    private void copyFromDto(Area entity, AreaDTO dto) {
        entity.setName(dto.getName());
    }

    private AreaDTO toDto(Area entity) {
        AreaDTO dto = new AreaDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        return dto;
    }
}
