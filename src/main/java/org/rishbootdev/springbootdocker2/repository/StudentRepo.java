package org.rishbootdev.springbootdocker2.repository;

import org.rishbootdev.springbootdocker2.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Integer> {
}
