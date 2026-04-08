package com.example.demo.repo;

import com.example.demo.entite.EntiteUser;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoUser extends JpaRepository <EntiteUser, Long> {


}
