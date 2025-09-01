package com.StudentMarkingSystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.StudentMarkingSystem.Model.Marksheet;
import com.StudentMarkingSystem.Model.StudentDetails;
import com.StudentMarkingSystem.Repository.StudentDetailRepository;
import com.StudentMarkingSystem.Repository.MarksheetRepository;

@RestController
public class EntryController {

    @Autowired
    private StudentDetailRepository studentDetailRepository;

    @Autowired
    private MarksheetRepository marksheetRepository;

    @GetMapping("/result")
    public ResponseEntity<Marksheet> showOutput(@RequestParam("rollNumber") Long rollNumber) {

       StudentDetails student = studentDetailRepository.findByRollNumber(rollNumber);

       if (student == null) {
            return ResponseEntity.badRequest().build();
        }

      Marksheet m = marksheetRepository.findByRollNumber(student);

      if (m == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(m);
    }
}

