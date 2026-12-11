package com.factory;

import com.dao.StudentDAO;

import com.dao.CourseDAO;
import com.dao.CourseDAOImpl;

import com.dao.EnrollmentDAO;
import com.dao.EnrollmentDAOImpl;
import com.dao.StudentDAOImpl;

public class DAOFactory {
	private DAOFactory() {
		
	}
	public static StudentDAO getStudentDAO() {
		return new StudentDAOImpl();
	}
	public static CourseDAO getCourseDAO() {
        return new CourseDAOImpl();
    }

    public static EnrollmentDAO getEnrollmentDAO() {
        return new EnrollmentDAOImpl();
    }
}
