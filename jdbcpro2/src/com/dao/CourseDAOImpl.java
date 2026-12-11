package com.dao;

import java.sql.SQLException;

import com.db.DBConnection;
import com.exception.CourseException;
import com.model.Course;

public final class CourseDAOImpl implements CourseDAO {

    String addCourse = "INSERT INTO courses(course_name, fees) VALUES(?,?)";

    @Override
    public void addCourse(Course course) throws CourseException {

        if (course.fees() <= 0) {
            throw new CourseException("Course fees must be greater than zero");
        }

        try {
            var con = DBConnection.getInstance().getConnection();
            var ps = con.prepareStatement(addCourse);

            ps.setString(1, course.courseName());
            ps.setDouble(2, course.fees());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Course added successfully!");
            } else {
                throw new CourseException("Unable to add course");
            }

        } catch (SQLException | IllegalStateException e) {
            throw new CourseException("Unable to add course: " + e.getMessage());
        }
    }
}