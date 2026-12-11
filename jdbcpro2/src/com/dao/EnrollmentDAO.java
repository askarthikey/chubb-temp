package com.dao;

import com.exception.EnrollmentException;

public sealed interface EnrollmentDAO permits EnrollmentDAOImpl {

    public void enrollStudent(int studentId, int courseId) throws EnrollmentException;

    public void updateEnrollmentStatus(int enrollmentId, String status)
            throws EnrollmentException;

    public void cancelEnrollment(int enrollmentId) throws EnrollmentException;

    public void getCoursesByStudent(int studentId) throws EnrollmentException;

    public void getStudentsByCourse(int courseId) throws EnrollmentException;

    public void getTotalActiveFees(int studentId) throws EnrollmentException;

}