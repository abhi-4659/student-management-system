package net.abhi.Student_managementSystem.mapper;

import net.abhi.Student_managementSystem.dto.StudentDto;
import net.abhi.Student_managementSystem.entity.Student;

public class StudentMapper {
    public static StudentDto mapToStudentDto(Student studnet){
        StudentDto studentDto = new StudentDto(
                studnet.getId(),
                studnet.getFirstName(),
                studnet.getLastName(),
                studnet.getEmail()
        );
        return studentDto;
    }
    public static Student mapToStudents(StudentDto studentDto){
        Student student = new Student(
                studentDto.getId(),
                studentDto.getFirstName(),
               studentDto.getLastName(),
        studentDto.getEmail()
        );
        return student;
    }

}
