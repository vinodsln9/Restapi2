package com.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.Entity.StudentEntity;
import com.api.request.StudentRequest;
@Repository
public interface Studentrepository extends JpaRepository<StudentEntity,Long>{
public Optional<StudentEntity> findByRollnoAndName(long rollno,String name);
}
