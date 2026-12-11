
package com.main;

import java.util.List;

import com.dao.StudentDAO;
import com.exception.StudentException;
import com.factory.DAOFactory;
import com.model.Student;
import com.model.RegistrationResult;

public class exe2Main {

    public static void main(String[] args) {

    	var students = List.of(
    		    new Student("Apoorva", "Java", "apoorva@gmail.com"),
    		    new Student("Mahesh", "Python", "mahesh@gmail.com"),
    		    new Student("Haradeep", "Full Stack", "haradeep@gmail.com"),
    		    new Student("Karthik", "Java", "karthik@gmail.com"),
    		    new Student("Bharath", "Python", "bharath@gmail.com"),
    		    new Student("Rithish", "Full Stack", "rithish@gmail.com"),
    		    new Student("Srividya", "Java", "srividya@gmail.com"),
    		    new Student("Vamshi", "Python", "vamshi@gmail.com"),
    		    new Student("Nymeesha", "Full Stack", "nymeesha@gmail.com"),
    		    new Student("Soham", "Java", "soham@gmail.com")
    		);
        StudentDAO studentDAO = DAOFactory.getStudentDAO();

        try {
            System.out.println("""
                    =====================================
                       BULK STUDENT REGISTRATION
                    =====================================
                    """);

            var results = studentDAO.registerStudents(students);

            var total = results.size();

            var successful = results.stream()
                    .filter(RegistrationResult::success)
                    .count();

            var failed = total - successful;

            System.out.println("""
                    =====================================
                       REGISTRATION SUMMARY
                    =====================================
                    """);

            System.out.println("Total Requests     : " + total);
            System.out.println("Successful         : " + successful);
            System.out.println("Failed             : " + failed);

            System.out.println("""
                    =====================================
                    All registration tasks completed.
                    =====================================
                    """);

        } catch (StudentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
