package com.tyss.acoe.schoolManagement.controller;

import com.tyss.acoe.schoolManagement.ModelPojo.Student;
import com.tyss.acoe.schoolManagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/getAllStudents")
    public List<Student> getAllStudents(){
        System.out.println("All Students");
        return studentRepository.findAll();
    }

    @GetMapping("/getStudentById")
    public Student getStudentById(@RequestParam Long id){
        System.out.println(id);
        System.out.println("Get Student By Id");
        return studentRepository.findById(id).get();
    }

    @PostMapping("/createStudent")
    public Student createStudent(@RequestBody Student student){
        System.out.println(student);
        Student savedStudent = studentRepository.save(student);
        System.out.println(savedStudent.getStudentId());
        System.out.println("Create Student");
        return  savedStudent;
    }

    @PutMapping("/updateStudent")
    public Student updateStudent(@RequestBody Student student, @RequestParam Long id){
        Student dbStudent = studentRepository.findById(id).get();
        dbStudent.setAddress(student.getAddress());
        dbStudent.setAge(student.getAge());
        dbStudent.setFirstName(student.getFirstName());
        dbStudent.setLastName(student.getLastName());
        dbStudent.setMobileNumber(student.getMobileNumber());
        System.out.println("Update Student");
        return studentRepository.save(dbStudent);

    }

    @DeleteMapping("/deleteStudent")
    public void deleteStudent(@RequestParam Long id){
        System.out.println("Delete Student");
        studentRepository.deleteById(id);
    }
}
