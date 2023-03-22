package com.example.demo.Repo;

import com.example.demo.Models.users;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface UserRepository extends CrudRepository<users,Long>
{
    users findById(long id);
}
