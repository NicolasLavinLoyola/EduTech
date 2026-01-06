package com.example.EduTech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EduTech.model.noti;

@Repository
public interface notiRepository extends JpaRepository<noti, Integer>{

   
}
        


