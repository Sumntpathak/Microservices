package com.learn.tutorial.learning.service;
import com.learn.tutorial.learning.dto.UserDTO;

import java.util.List;

public interface UserService {

    List<UserDTO> getAllUsers();

    UserDTO getUserById(int id);

    UserDTO createUser(UserDTO userDTO);

}
