package com.sms.service;

import java.util.List;
import java.util.Map;

import com.sms.dto.StudentDto;
import com.sms.dto.request.AddStudentRequestDto;
import com.sms.dto.request.UpdateStudentRequestDto;

public interface StudentService {

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    StudentDto updateStudent(Long id, UpdateStudentRequestDto updateStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String,Object> updates);
    
    void deleteStudentById(Long id);

}
