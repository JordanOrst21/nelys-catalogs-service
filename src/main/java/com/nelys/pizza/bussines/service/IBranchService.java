package com.nelys.pizza.bussines.service;

import com.nelys.pizza.bussines.dto.BranchDTO;

import java.util.List;

public interface IBranchService {
    BranchDTO save(BranchDTO dto);

    BranchDTO update(BranchDTO dto);

    void delete(Integer id);
}
