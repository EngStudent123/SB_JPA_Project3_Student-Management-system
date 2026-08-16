package com.tka.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.entity.Student;
@Repository
public interface StudentDao extends JpaRepository<Student , Integer>{

}
