package com.example.demo.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "logs_tbl")
public class logs_tbl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String datetime;

    int user_id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }
}
