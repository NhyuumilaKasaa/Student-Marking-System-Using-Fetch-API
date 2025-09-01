package com.StudentMarkingSystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;

import java.util.List;

import com.StudentMarkingSystem.Model.StudentDetails;
import com.StudentMarkingSystem.Repository.StudentDetailRepository;
import com.StudentMarkingSystem.Service.StudentDetailsService;

@RestController
public class StudentDetailsController {

    @Autowired
    private StudentDetailRepository studentDetailRepository;

    // Using fetch api.
    // RequestBody looks at JSON body from fetch api and automatically converts it into studentDetails object.
    
    @PostMapping("/submit-student-details")
    public ResponseEntity<StudentDetails> submitStudentDetails(@RequestBody StudentDetails student) {
    StudentDetails saved = studentDetailRepository.save(student);
    return ResponseEntity.ok(saved); // returns JSON response
    }

    @Autowired
    private StudentDetailsService studentDetailsService;

    //Getting student by their roll number.

    @GetMapping("/submit-student-details/{rollNumber}")
    public ResponseEntity<StudentDetails> getStudentByRollNumber(@PathVariable Long rollNumber)
    {
        StudentDetails s=studentDetailsService.getStudentByRollNumber(rollNumber);
        return ResponseEntity.ok(s);
    }

    // Getting student by their grade.

    @GetMapping("/submit-student-details/grade/{grade}")
    public ResponseEntity<List<StudentDetails>> getStudentByGrade (@PathVariable Long grade)
    {
        List<StudentDetails> student=studentDetailsService.getStudentByGrade(grade);
        return ResponseEntity.ok(student);
    }

}

