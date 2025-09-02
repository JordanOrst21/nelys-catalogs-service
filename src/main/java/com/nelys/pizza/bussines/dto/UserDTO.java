package com.nelys.pizza.bussines.dto;

import com.nelys.pizza.bussines.domain.model.Branch;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {
    private Integer id;
    private String name;
    private String password;
    private Branch branch;
}
