package com.studentmanagement.service;

import com.studentmanagement.dto.StudentRequest;
import com.studentmanagement.dto.StudentResponse;
import com.studentmanagement.entity.Student;
import com.studentmanagement.exception.DuplicateEmailException;
import com.studentmanagement.exception.StudentNotFoundException;
import com.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        String email = request.email().trim();
        if (studentRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException(email);
        }
        Student student = new Student();
        apply(student, request, true);
        return StudentResponse.from(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public StudentResponse getById(Long id) {
        return StudentResponse.from(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> list(String branch, Integer yop) {
        String normalizedBranch = blankToNull(branch);
        return studentRepository.search(normalizedBranch, yop).stream()
                .map(StudentResponse::from)
                .toList();
    }

    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
        Student student = findOrThrow(id);
        String email = request.email().trim();
        if (studentRepository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new DuplicateEmailException(email);
        }
        apply(student, request, false);
        return StudentResponse.from(studentRepository.save(student));
    }

    @Transactional
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
    }

    private Student findOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    private void apply(Student student, StudentRequest request, boolean creating) {
        student.setFullName(request.fullName().trim());
        student.setEmail(request.email().trim());
        student.setPhone(request.phone().trim());
        student.setBranch(request.branch().trim());
        student.setYop(request.yop());
        if (request.active() != null) {
            student.setActive(request.active());
        } else if (creating) {
            student.setActive(true);
        }
    }

    private String blankToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
