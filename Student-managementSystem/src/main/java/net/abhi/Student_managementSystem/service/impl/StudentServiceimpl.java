package net.abhi.Student_managementSystem.service.impl;

import net.abhi.Student_managementSystem.dto.StudentDto;
import net.abhi.Student_managementSystem.entity.Student;
import net.abhi.Student_managementSystem.mapper.StudentMapper;
import net.abhi.Student_managementSystem.repo.StudentRepository;
import net.abhi.Student_managementSystem.service.StudentSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceimpl implements StudentSerivce {

    private StudentRepository studentRepository;

    @Autowired
    public StudentServiceimpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentDto> studentDtos = students.stream()
                .map((student)-> StudentMapper.mapToStudentDto(student))
                .collect(Collectors.toList());
        return studentDtos;
    }
}
