package com.learning.demo.repo;
import com.learning.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface StudentRepository extends JpaRepository<Student, Integer>  {
    Optional<Student> findByRollNo(Integer rollNo);
}
