package com.example.demo.Controllers;

import com.example.demo.Models.users;
import com.example.demo.Repo.UserRepository;
import com.example.demo.Services.Kafka.KafkaProducerService;
import com.example.demo.Services.Log.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/")
@RestController
public class HomeController
{

    @Autowired
    UserRepository up;

    @Autowired
    LogService LogServ;

    @Autowired
    KafkaProducerService KafkaPro;


    @RequestMapping("/")
    public String Index()
    {
        up.save(new users("salam","man","reza"));

        //Get add log
//        LogServ.AddLog("2025",1);
        KafkaPro.SendMessage("Hello world test message");


        return "Hello";
    }

}
