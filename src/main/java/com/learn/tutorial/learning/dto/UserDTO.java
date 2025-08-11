package com.learn.tutorial.learning.dto;

public class UserDTO {
    public int id ;
    public String name;
    public String email;

    public UserDTO() {
    }

    public UserDTO(int id, String name , String email){
        this.id = id;
        this.name = name;
        this.email = email;
    }
}
