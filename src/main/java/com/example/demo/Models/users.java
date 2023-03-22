package com.example.demo.Models;

import jakarta.persistence.*;

@Entity
@Table
public class users
{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    int id;
    String username;
    String password;
    String nameandfamily;

    public users(String username, String password, String nameandfamily) {
        this.username = username;
        this.password = password;
        this.nameandfamily = nameandfamily;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNameandfamily() {
        return nameandfamily;
    }

    public void setNameandfamily(String nameandfamily) {
        this.nameandfamily = nameandfamily;
    }
}
