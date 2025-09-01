package com.StudentMarkingSystem.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

import com.StudentMarkingSystem.Model.Marksheet;
import com.StudentMarkingSystem.Model.StudentDetails;
import com.StudentMarkingSystem.DTO.MarksheetDto;

import com.StudentMarkingSystem.Repository.StudentDetailRepository;
import com.StudentMarkingSystem.Repository.MarksheetRepository;

import com.StudentMarkingSystem.Service.MarksheetService;

@RestController
public class MarksheetController {

    @Autowired
    private MarksheetRepository marksheetRepository;

    @Autowired
    private StudentDetailRepository studentDetailRepository;
 
    @Autowired
    private MarksheetService marksheetService;

    // Using fetch api.

    @PostMapping("/submit-marks")
    public ResponseEntity<Marksheet> submitMarksheet(@RequestBody MarksheetDto dto) {

        StudentDetails student = studentDetailRepository.findByRollNumber(dto.getRollNumber());

        if (student == null) {
            return ResponseEntity.badRequest().build();
        }

        Marksheet marksheet = new Marksheet();
        
        marksheet.setStudentName(dto.getStudentName());
        marksheet.setRollNumber(student);
        marksheet.setGrade(dto.getGrade());
        marksheet.setSection(dto.getSection());
        marksheet.setMaths(dto.getMaths());
        marksheet.setScience(dto.getScience());
        marksheet.setEnglish(dto.getEnglish());
        marksheet.setOptionalMaths(dto.getOptionalMaths());

        Map<String, Object> mark = marksheetService.calculateTotalMarks(
            marksheet.getMaths(),
            marksheet.getScience(),
            marksheet.getEnglish(),
            marksheet.getOptionalMaths());

        Long totalMarks = (Long) mark.get("totalMarks");
        float gpa = (float) mark.get("gpa");
        marksheet.setTotalMarks(totalMarks);
        marksheet.setGpa(gpa);

        Marksheet saved = marksheetRepository.save(marksheet);
        return ResponseEntity.ok(saved);
    }


    // Find student by Roll Number.

    @GetMapping("/get-student/{rollNumber}")
    public ResponseEntity<Marksheet> findByRollNumber(@PathVariable Long rollNumber) {
        Marksheet marksheet = marksheetService.findByRollNumber(rollNumber);
        return ResponseEntity.ok(marksheet);
    }

}
