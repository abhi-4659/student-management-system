package net.abhi.Student_managementSystem.repo;


import net.abhi.Student_managementSystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long>{
}
