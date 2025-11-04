package com.aryabehera.api.LearningRESTAPIs.controller;

import com.aryabehera.api.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.aryabehera.api.LearningRESTAPIs.dto.StudentDto;
import com.aryabehera.api.LearningRESTAPIs.entity.Student;
import com.aryabehera.api.LearningRESTAPIs.repository.StudentReporitory;
import com.aryabehera.api.LearningRESTAPIs.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService StudentService;


    @GetMapping//("/students")
    public ResponseEntity<List<StudentDto>> getStudent() {
       // return ResponseEntity.status(HttpStatus.Ok).body(StudentService.getAllStudents());
        return ResponseEntity.ok(StudentService.getAllStudents());
    }


    @GetMapping("/{id}")
        public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
            return ResponseEntity.ok(StudentService.getStudentById(id));
        }

     @PostMapping//("/students")
    public ResponseEntity<StudentDto> craeteNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(StudentService.createNewStudent(addStudentRequestDto));

     }
     @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteAStudent(@PathVariable Long id){
        StudentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
     }

     @PutMapping("/{id}")
    public ResponseEntity<StudentDto>updateStudent(@PathVariable Long id,
                                                   @RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.ok(StudentService.updateStudent(id,addStudentRequestDto));
     }

     @PatchMapping("/{id}")
     public ResponseEntity<StudentDto>updatePartialStudent(@PathVariable Long id,
                                                           @RequestBody Map<String,Object>updates){
         return ResponseEntity.ok(StudentService.updatePartialStudent(id,updates));
     }
    }

