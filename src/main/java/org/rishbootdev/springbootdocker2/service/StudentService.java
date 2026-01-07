package org.rishbootdev.springbootdocker2.service;


import org.rishbootdev.springbootdocker2.model.Student;
import org.rishbootdev.springbootdocker2.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repo;

    public Student add(Student st){
        return repo.save(st);
    }
    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    public Student getStudentById(Integer id){
        return repo.findById(id).orElseThrow(()->
                new RuntimeException("The Student with the id: "+id+" is not found in the database"));
    }
}
