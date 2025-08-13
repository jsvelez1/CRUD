package com.example.controller;

import com.example.dao.UserDao;
import com.example.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserDao userDao;

    @RequestMapping("/")
    public String list(Model model) {
        model.addAttribute("users", userDao.list());
        return "list";
    }

    @RequestMapping("/new")
    public String newUser(Model model) {
        model.addAttribute("user", new User());
        return "form";
    }

    @RequestMapping(value="/save", method=RequestMethod.POST)
    public String save(@ModelAttribute("user") User user) {
        if (user.getId() == 0) {
            userDao.save(user);
        } else {
            userDao.update(user);
        }
        return "redirect:/";
    }

    @RequestMapping("/edit")
    public String edit(@RequestParam int id, Model model) {
        model.addAttribute("user", userDao.get(id));
        return "form";
    }

    @RequestMapping("/delete")
    public String delete(@RequestParam int id) {
        userDao.delete(id);
        return "redirect:/";
    }
}
