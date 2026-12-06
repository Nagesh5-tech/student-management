package com.studentmanagement.dto;

import com.studentmanagement.entity.Student;

import java.time.LocalDateTime;

public record StudentResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        String branch,
        Integer yop,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static StudentResponse from(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFullName(),
                student.getEmail(),
                student.getPhone(),
                student.getBranch(),
                student.getYop(),
                student.isActive(),
                student.getCreatedAt(),
                student.getUpdatedAt()
        );
    }
}
