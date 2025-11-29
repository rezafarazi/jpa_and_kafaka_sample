package com.example.demo.Repo;

import com.example.demo.Models.logs_tbl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepository extends JpaRepository<logs_tbl,Integer> {

}
