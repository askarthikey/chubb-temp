package com.model;

import java.sql.Date;

public record Enrollment(
    int enrollmentId,
    int studentId,
    int courseId,
    Date enrollmentDate,
    String status
) {
}