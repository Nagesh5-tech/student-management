package com.studentmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record StudentRequest(
        @NotBlank(message = "fullName is required")
        @Size(max = 100, message = "fullName must be at most 100 characters")
        String fullName,

        @NotBlank(message = "email is required")
        @Email(message = "email must be a valid email address")
        @Size(max = 150, message = "email must be at most 150 characters")
        String email,

        @NotBlank(message = "phone is required")
        @Pattern(regexp = "^[0-9+\\-() ]{7,20}$", message = "phone must be 7 to 20 digits and may include + - ( ) or spaces")
        String phone,

        @NotBlank(message = "branch is required")
        @Size(max = 50, message = "branch must be at most 50 characters")
        String branch,

        @NotNull(message = "yop is required")
        @Min(value = 1950, message = "yop must be 1950 or later")
        @Max(value = 2100, message = "yop must be 2100 or earlier")
        Integer yop,

        Boolean active
) {
}
