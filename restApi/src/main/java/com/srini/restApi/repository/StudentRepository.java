package com.srini.restApi.repository;
import com.srini.restApi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {
}

