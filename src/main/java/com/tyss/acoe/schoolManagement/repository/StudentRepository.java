package com.tyss.acoe.schoolManagement.repository;

import com.tyss.acoe.schoolManagement.ModelPojo.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
