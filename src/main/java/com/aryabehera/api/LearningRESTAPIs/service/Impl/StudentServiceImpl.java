package com.aryabehera.api.LearningRESTAPIs.service.Impl;

import com.aryabehera.api.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.aryabehera.api.LearningRESTAPIs.dto.StudentDto;
import com.aryabehera.api.LearningRESTAPIs.entity.Student;
import com.aryabehera.api.LearningRESTAPIs.repository.StudentReporitory;
import com.aryabehera.api.LearningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentReporitory studentrepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentrepository.findAll();

        return students.stream().map(
                        student -> modelMapper.map(student, StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentrepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student student=studentrepository.save(newStudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentrepository.existsById(id)){
            throw new IllegalArgumentException("Student not found with id: " + id);
        }
        studentrepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentrepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        modelMapper.map(addStudentRequestDto, student);
        student = studentrepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentrepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        updates.forEach((field, value) -> {
            switch (field) {
                case "name" :
                    student.setName((String) value);
                    break;
                case "email" :
                    student.setEmail((String) value);
                    break;
                default : throw new IllegalArgumentException("field is not supported");
            }
        });
        Student savedStudent = studentrepository.save(student);
        return modelMapper.map(savedStudent, StudentDto.class);
    }

}
