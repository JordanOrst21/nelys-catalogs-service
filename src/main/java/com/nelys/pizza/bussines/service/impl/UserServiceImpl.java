package com.nelys.pizza.bussines.service.impl;

import com.nelys.pizza.bussines.domain.model.Area;
import com.nelys.pizza.bussines.domain.model.Branch;
import com.nelys.pizza.bussines.domain.model.User;
import com.nelys.pizza.bussines.domain.repository.AreaRepository;
import com.nelys.pizza.bussines.domain.repository.BranchRepository;
import com.nelys.pizza.bussines.domain.repository.UserRepository;
import com.nelys.pizza.bussines.dto.AreaDTO;
import com.nelys.pizza.bussines.dto.UserDTO;
import com.nelys.pizza.bussines.service.IAreaService;
import com.nelys.pizza.bussines.service.IUserService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class UserServiceImpl implements IUserService {

    @Inject
    UserRepository userRepository;

    @Inject
    BranchRepository branchRepository;

    @Transactional
    public UserDTO save(UserDTO dto){
        User user = new User();
        copyFromDto(user, dto);
        userRepository.save(user);

        return toDto(user);
    }

    @Transactional
    public UserDTO update(UserDTO dto) {
        User user = userRepository.findById(dto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id " + dto.getId()));

        copyFromDto(user, dto);

        userRepository.save(user);

        return toDto(user);
    }

    @Transactional
    public void delete(Integer id) {
        if (!userRepository.existsById(id)) {
            throw new EntityNotFoundException("Usuario no encontrado con id " + id);
        }

        userRepository.deleteById(id);
    }

    private void copyFromDto(User entity, UserDTO dto){
        entity.setName(dto.getName());

        if(dto.getPassword() != null && !dto.getPassword().isEmpty()){
            String hashed = BCrypt.hashpw(dto.getPassword(), BCrypt.gensalt());
            entity.setPassword(hashed);
        }

        if (dto.getBranch() != null) {
            Optional<Branch> branchOpt = branchRepository.findById(dto.getBranch().getId());
            branchOpt.ifPresent(entity::setBranch);
        }
    }

    private UserDTO toDto(User entity){
        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setBranch(entity.getBranch());
        return dto;
    }

    public List<UserDTO> getAll() {
        return userRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public UserDTO findByName(String username) {
        Optional<User> userOpt = userRepository.findByName(username);
        return userOpt.map(this::toDto).orElse(null);
    }

    public boolean validateUser(String username, String password) {
        Optional<User> userOpt = userRepository.findByName(username);
        return userOpt.map(user -> BCrypt.checkpw(password, user.getPassword())).orElse(false);
    }



}