package com.siddharth.student.controller;

import com.siddharth.student.dto.StudentDTO;
import com.siddharth.student.entity.Student;
import com.siddharth.student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/add")
    public Student addStudent(@Valid @RequestBody Student student){
        return service.addStudent(student);
    }

    @GetMapping("/all")
    public List<StudentDTO> getAll(){
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentDTO getById(@PathVariable int id){
        return service.getStudentById(id);
    }

    @PutMapping("/update")
    public Student update(@RequestBody Student student){
        return service.updateStudent(student);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        service.deleteStudent(id);
        return "Deleted Successfully";
    }

    @GetMapping("/page")
    public Page<StudentDTO> getStudentsPage(
            @RequestParam int page,
            @RequestParam int size){
        return service.getStudentsWithPagination(page,size);
    }
}