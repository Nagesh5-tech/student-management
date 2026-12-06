package com.studentmanagement.repository;

import com.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

    @Query("""
            SELECT s FROM Student s
            WHERE (:branch IS NULL OR LOWER(s.branch) = LOWER(:branch))
              AND (:yop IS NULL OR s.yop = :yop)
            ORDER BY s.id DESC
            """)
    List<Student> search(@Param("branch") String branch, @Param("yop") Integer yop);
}
