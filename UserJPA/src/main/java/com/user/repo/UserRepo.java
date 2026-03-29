package com.user.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import com.user.model.User;

@EnableJpaRepositories
@Repository
public interface UserRepo extends JpaRepository<User, Long>{

}
