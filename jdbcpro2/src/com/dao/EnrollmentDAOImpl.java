package com.dao;

import java.sql.SQLException;

import com.db.DBConnection;
import com.exception.EnrollmentException;

public final class EnrollmentDAOImpl implements EnrollmentDAO {

    String enroll = """
            INSERT INTO enrollments
            (student_id, course_id, enrollment_date, status)
            VALUES (?, ?, CURDATE(), 'ACTIVE')
            """;

    @Override
    public void enrollStudent(int studentId, int courseId)
            throws EnrollmentException {

        try {
            var con = DBConnection.getInstance().getConnection();
            var ps = con.prepareStatement(enroll);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student enrolled successfully!");
            } else {
                throw new EnrollmentException("Unable to enroll student");
            }

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                throw new EnrollmentException(
                        "Invalid student/course ID or student already enrolled in this course");
            }

            throw new EnrollmentException("Enrollment failed: " + e.getMessage());

        } catch (IllegalStateException e) {
            throw new EnrollmentException("Database connection failed");
        }
    }


    @Override
    public void updateEnrollmentStatus(int enrollmentId, String status)
            throws EnrollmentException {

        if (!status.equalsIgnoreCase("ACTIVE")
                && !status.equalsIgnoreCase("PENDING")
                && !status.equalsIgnoreCase("CANCELLED")) {

            throw new EnrollmentException("Invalid enrollment status");
        }

        try {
            var con = DBConnection.getInstance().getConnection();

            String update = """
                    UPDATE enrollments
                    SET status = ?
                    WHERE enrollment_id = ?
                    """;

            var ps = con.prepareStatement(update);

            ps.setString(1, status.toUpperCase());
            ps.setInt(2, enrollmentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Enrollment status updated!");
            } else {
                throw new EnrollmentException("Enrollment not found");
            }

        } catch (SQLException | IllegalStateException e) {
            throw new EnrollmentException("Unable to update status: " + e.getMessage());
        }
    }

    @Override
    public void cancelEnrollment(int enrollmentId)
            throws EnrollmentException {

        try {
            var con = DBConnection.getInstance().getConnection();

            String cancel = """
                    UPDATE enrollments
                    SET status = 'CANCELLED'
                    WHERE enrollment_id = ?
                    """;

            var ps = con.prepareStatement(cancel);

            ps.setInt(1, enrollmentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Enrollment cancelled successfully!");
            } else {
                throw new EnrollmentException("Enrollment not found");
            }

        } catch (SQLException | IllegalStateException e) {
            throw new EnrollmentException("Unable to cancel enrollment: " + e.getMessage());
        }
    }


    @Override
    public void getCoursesByStudent(int studentId)
            throws EnrollmentException {

        try {
            var con = DBConnection.getInstance().getConnection();

            String query = """
                    SELECT c.course_id, c.course_name, c.fees,
                           e.enrollment_id, e.enrollment_date, e.status
                    FROM enrollments e
                    JOIN courses c ON e.course_id = c.course_id
                    WHERE e.student_id = ?
                    """;

            var ps = con.prepareStatement(query);
            ps.setInt(1, studentId);

            var rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "Enrollment ID: " + rs.getInt("enrollment_id")
                        + " | Course ID: " + rs.getInt("course_id")
                        + " | Course: " + rs.getString("course_name")
                        + " | Fees: " + rs.getBigDecimal("fees")
                        + " | Date: " + rs.getDate("enrollment_date")
                        + " | Status: " + rs.getString("status")
                );
            }

            if (!found) {
                System.out.println("No enrollments found for this student");
            }

        } catch (SQLException | IllegalStateException e) {
            throw new EnrollmentException("Unable to fetch courses: " + e.getMessage());
        }
    }


    @Override
    public void getStudentsByCourse(int courseId)
            throws EnrollmentException {

        try {
            var con = DBConnection.getInstance().getConnection();

            String query = """
                    SELECT s.id, s.name, s.email,
                           e.enrollment_id, e.enrollment_date, e.status
                    FROM enrollments e
                    JOIN students s ON e.student_id = s.id
                    WHERE e.course_id = ?
                    """;

            var ps = con.prepareStatement(query);
            ps.setInt(1, courseId);

            var rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "Student ID: " + rs.getInt("id")
                        + " | Name: " + rs.getString("name")
                        + " | Email: " + rs.getString("email")
                        + " | Enrollment ID: " + rs.getInt("enrollment_id")
                        + " | Date: " + rs.getDate("enrollment_date")
                        + " | Status: " + rs.getString("status")
                );
            }

            if (!found) {
                System.out.println("No students found for this course");
            }

        } catch (SQLException | IllegalStateException e) {
            throw new EnrollmentException("Unable to fetch students: " + e.getMessage());
        }
    }
    
    @Override
    public void getTotalActiveFees(int studentId)
            throws EnrollmentException {

        try {
            var con = DBConnection.getInstance().getConnection();

            String query = """
                    SELECT COALESCE(SUM(c.fees), 0) AS total_fees
                    FROM enrollments e
                    JOIN courses c ON e.course_id = c.course_id
                    WHERE e.student_id = ?
                    AND e.status = 'ACTIVE'
                    """;

            var ps = con.prepareStatement(query);

            ps.setInt(1, studentId);

            var rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                        "Total active enrollment fees: "
                        + rs.getBigDecimal("total_fees")
                );
            }

        } catch (SQLException | IllegalStateException e) {
            throw new EnrollmentException("Unable to calculate fees: " + e.getMessage());
        }
    }
}