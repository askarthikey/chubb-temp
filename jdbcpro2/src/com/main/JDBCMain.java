
package com.main;

import java.util.Scanner;

import com.dao.CourseDAO;
import com.dao.EnrollmentDAO;
import com.dao.StudentDAO;

import com.exception.CourseException;
import com.exception.EnrollmentException;
import com.exception.StudentException;

import com.factory.DAOFactory;
import com.model.Course;

public class JDBCMain {

    public static void main(String[] args) {

        var sc = new Scanner(System.in);

        var courseDAO = DAOFactory.getCourseDAO();
        var enrollmentDAO = DAOFactory.getEnrollmentDAO();
        var studentDAO = DAOFactory.getStudentDAO();

        while (true) {

            System.out.println("""
                    
                    ===== STUDENT COURSE ENROLLMENT SYSTEM =====
                    1. Add New Course
                    2. Enroll Existing Student into Course
                    3. Change Enrollment Status
                    4. Cancel Enrollment
                    5. Display All Courses of a Student
                    6. Display All Students in a Course
                    7. Calculate Total Active Enrollment Fees
                    8. Display All Students
                    9. Display Student by ID
                    10. Update Student Name
                    11. Delete Student
                    12. Exit
                    """);

            System.out.print("Enter your choice: ");
            var choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1 -> {

                        System.out.print("Enter course name: ");
                        var name = sc.nextLine();

                        System.out.print("Enter course fees: ");
                        var fees = sc.nextDouble();
                        sc.nextLine();

                        var course = new Course(0, name, fees);

                        courseDAO.addCourse(course);
                    }

                    case 2 -> {

                        System.out.print("Enter student ID: ");
                        var studentId = sc.nextInt();

                        System.out.print("Enter course ID: ");
                        var courseId = sc.nextInt();
                        sc.nextLine();

                        enrollmentDAO.enrollStudent(studentId, courseId);
                    }

                    case 3 -> {

                        System.out.print("Enter enrollment ID: ");
                        var enrollmentId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new status (ACTIVE/PENDING/CANCELLED): ");
                        var status = sc.nextLine();

                        enrollmentDAO.updateEnrollmentStatus(enrollmentId, status);
                    }

                    case 4 -> {

                        System.out.print("Enter enrollment ID to cancel: ");
                        var enrollmentId = sc.nextInt();
                        sc.nextLine();

                        enrollmentDAO.cancelEnrollment(enrollmentId);
                    }

                    case 5 -> {

                        System.out.print("Enter student ID: ");
                        var studentId = sc.nextInt();
                        sc.nextLine();

                        enrollmentDAO.getCoursesByStudent(studentId);
                    }

                    case 6 -> {

                        System.out.print("Enter course ID: ");
                        var courseId = sc.nextInt();
                        sc.nextLine();

                        enrollmentDAO.getStudentsByCourse(courseId);
                    }

                    case 7 -> {

                        System.out.print("Enter student ID: ");
                        var studentId = sc.nextInt();
                        sc.nextLine();

                        enrollmentDAO.getTotalActiveFees(studentId);
                    }

                    case 8 -> {

                        var students = studentDAO.getAllStudents();

                        if (students.isEmpty()) {
                            System.out.println("No students found");
                        } else {
                            students.forEach(System.out::println);
                        }
                    }

                    case 9 -> {

                        System.out.print("Enter student ID: ");
                        var id = sc.nextInt();
                        sc.nextLine();

                        studentDAO.getStudentById(id);
                    }

                    case 10 -> {

                        System.out.print("Enter student ID: ");
                        var id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new student name: ");
                        var name = sc.nextLine();

                        studentDAO.updateStudentById(id, name);
                    }

                    case 11 -> {

                        System.out.print("Enter student ID to delete: ");
                        var id = sc.nextInt();
                        sc.nextLine();

                        studentDAO.delteStudentById(id);
                    }

                    case 12 -> {

                        System.out.println("Exiting application...");
                        sc.close();
                        return;
                    }

                    default -> System.out.println("Invalid choice!");
                }

            } catch (CourseException | EnrollmentException | StudentException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Invalid input: " + e.getMessage());
                sc.nextLine();
            }
        }
    }
}
