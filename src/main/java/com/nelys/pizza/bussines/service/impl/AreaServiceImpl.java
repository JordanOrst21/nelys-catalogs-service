package com.nelys.pizza.bussines.service.impl;

import com.nelys.pizza.bussines.domain.model.Area;
import com.nelys.pizza.bussines.domain.repository.AreaRepository;
import com.nelys.pizza.bussines.dto.AreaDTO;
import com.nelys.pizza.bussines.service.IAreaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class AreaServiceImpl implements IAreaService  {

    @Inject
    AreaRepository areaRepository;

    @Transactional
    public AreaDTO save(AreaDTO dto){
        Area area = new Area();
        copyFromDto(area, dto);
        areaRepository.save(area); // usar persist() en Quarkus / Panache
        return toDto(area);
    }

    private void copyFromDto(Area entity, AreaDTO dto){
        entity.setName(dto.getName());
    }

    private AreaDTO toDto(Area entity){
        AreaDTO dto = new AreaDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        return dto;
    }
}