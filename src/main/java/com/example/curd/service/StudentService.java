package com.example.curd.service;

import com.example.curd.model.StudentModel;
import com.example.curd.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<StudentModel> getAll() { return repo.findAll(); }

    public StudentModel save(StudentModel s) { return repo.save(s); }

    public void delete(Long id) { repo.deleteById(id); }

    public StudentModel get(Long id) { return repo.findById(id).orElse(null); }
}
