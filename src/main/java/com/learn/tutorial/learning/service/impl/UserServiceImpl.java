package com.learn.tutorial.learning.service.impl;

import com.learn.tutorial.learning.dto.UserDTO;
import com.learn.tutorial.learning.service.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.hibernate.internal.util.collections.ArrayHelper.forEach;

@Service
public class UserServiceImpl implements UserService {

    List<UserDTO> userDTOList = new ArrayList<>(Arrays.asList(
            new UserDTO(1, "Sumant", "sumant@gmail.com"),
            new UserDTO(2, "Shahil", "shahil@gmail.com")
    ));

    @Override
    public List<UserDTO> getAllUsers() {
        return userDTOList;
    }

    @Override
    public UserDTO getUserById(int id) {

        for(UserDTO user : userDTOList){
            if(user.id == id){
                return user;
            }
        }

        return null;
    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {

        userDTOList.add(userDTO);
        return userDTO;
    }
}
