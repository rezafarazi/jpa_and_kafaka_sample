package com.example.demo.Controllers;

import com.example.demo.Models.users;
import com.example.demo.Repo.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/")
@RestController
public class HomeController
{

    @RequestMapping("/")
    public String Index()
    {
        return "Hello";
    }

}
