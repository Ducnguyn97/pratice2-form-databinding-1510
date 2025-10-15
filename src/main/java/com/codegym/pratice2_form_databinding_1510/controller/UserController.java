package com.codegym.pratice2_form_databinding_1510.controller;

import com.codegym.pratice2_form_databinding_1510.model.Login;
import com.codegym.pratice2_form_databinding_1510.model.User;
import com.codegym.pratice2_form_databinding_1510.service.UserDAO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class UserController {
    @GetMapping("/home")
    public ModelAndView home(){
        ModelAndView modelAndView = new ModelAndView("home");
        //controller -> view
        modelAndView.addObject("login",new Login());
        return modelAndView;
    }
    @PostMapping("/login")
    public ModelAndView login(@ModelAttribute("login") Login login){
        User user = UserDAO.checkLogin(login);
        ModelAndView modelAndView;
        if(user ==null){
            modelAndView = new ModelAndView("error");
            modelAndView.addObject("error","Invalid account or password");
        }else{
            modelAndView = new ModelAndView("user");
            modelAndView.addObject("user",user);
        }
        return modelAndView;
    }
}
