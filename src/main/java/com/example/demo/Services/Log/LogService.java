package com.example.demo.Services.Log;

import com.example.demo.Models.logs_tbl;
import com.example.demo.Repo.LogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogService
{

    @Autowired
    private LogRepository LogRepo;

    public void AddLog(String datetime,int user_id){

        logs_tbl log=new logs_tbl();
        log.setDatetime(datetime);
        log.setUser_id(user_id);

        LogRepo.save(log);
    }

}
