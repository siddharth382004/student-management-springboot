package com.siddharth.student.service;

import com.siddharth.student.dto.StudentDTO;
import com.siddharth.student.entity.Student;
import com.siddharth.student.exception.ResourceNotFoundException;
import com.siddharth.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student addStudent(Student student){
        return repo.save(student);
    }

    public List<StudentDTO> getAllStudents(){
        return repo.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public StudentDTO getStudentById(int id){
        Student student = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));

        return convertToDTO(student);
    }

    public Student updateStudent(Student student){
        return repo.save(student);
    }

    public void deleteStudent(int id){
        repo.deleteById(id);
    }

    public Page<StudentDTO> getStudentsWithPagination(int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return repo.findAll(pageable)
                .map(this::convertToDTO);
    }

    private StudentDTO convertToDTO(Student student){
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        return dto;
    }
}