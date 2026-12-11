package com.dao;

import com.exception.CourseException;
import com.model.Course;

public sealed interface CourseDAO permits CourseDAOImpl {

    public void addCourse(Course course) throws CourseException;

}