package com.codegym.pratice2_form_databinding_1510.service;

import com.codegym.pratice2_form_databinding_1510.model.Login;
import com.codegym.pratice2_form_databinding_1510.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    private static final List<User> users;

    static{
        users = new ArrayList<>();
        users.add(new User("john", "12345", "john@gmail.com", "john", 18));
        users.add(new User("bill", "123456", "bill@gmail.com", "bill", 19));
    }
   public static User checkLogin(Login login){
        for(User user : users){
           if(user.getAccount().equals(login.getAccount()) && user.getPassword().equals(login.getPassword())){
               return user;
           }
        }
        return null;
   }
}
