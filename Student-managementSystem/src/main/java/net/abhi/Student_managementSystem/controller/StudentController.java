package net.abhi.Student_managementSystem.controller;

import net.abhi.Student_managementSystem.dto.StudentDto;
import net.abhi.Student_managementSystem.service.StudentSerivce ;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class StudentController {

    private StudentSerivce studentService;

    public StudentController(StudentSerivce studentService) {
        this.studentService = studentService;
    }
    //handler method to handel list students request
    @GetMapping("/students")
    public String ListStudents(Model model){
        List<StudentDto> students = studentService.getAllStudents();
        model.addAttribute("students",students);
        return "students";

    }
    // handler method for new student request
    @GetMapping("/students/new")
    public String newStudent(Model model){
        //student model object to store student data
        StudentDto studentDto = new StudentDto();
        model.addAttribute("student",studentDto);
        return "create_student";
    }
 //

}
