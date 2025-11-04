package com.aryabehera.api.LearningRESTAPIs.repository;

import com.aryabehera.api.LearningRESTAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentReporitory extends JpaRepository<Student,Long> {
}
