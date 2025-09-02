package com.nelys.pizza.bussines.service;

import com.nelys.pizza.bussines.dto.UserDTO;

import java.util.List;

public interface IUserService {
    UserDTO save(UserDTO dto);

    UserDTO update(UserDTO dto);

    void delete(Integer id);

    UserDTO findByName(String username);

    boolean validateUser(String username, String password);

    List<UserDTO> getAll();
}
