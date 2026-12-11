
package com.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import com.db.DBConnection;
import com.exception.StudentException;
import com.model.Student;
import com.model.RegistrationResult;

public final class StudentDAOImpl implements StudentDAO {

    String dataInsert = """
            INSERT INTO students(name, course, email)
            VALUES (?, ?, ?)
            """;

    @Override
    public void addStudent(Student student) throws StudentException {

        try (var con = DBConnection.getInstance().getConnection();
             var ps = con.prepareStatement(dataInsert)) {

            ps.setString(1, student.name());
            ps.setString(2, student.course());
            ps.setString(3, student.email());

            var rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("User added successfully!");
            } else {
                throw new StudentException("Unable to add student");
            }

        } catch (SQLException | IllegalStateException e) {
            throw new StudentException("Unable to insert student: " + e.getMessage());
        }
    }

    @Override
    public List<Student> getAllStudents() throws StudentException {

        String getStudents = "SELECT * FROM students";

        var result = new ArrayList<Student>();

        try (var con = DBConnection.getInstance().getConnection();
             var ps = con.prepareStatement(getStudents);
             var rs = ps.executeQuery()) {

            while (rs.next()) {

                var resStu = new Student(
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getString("email")
                );

                result.add(resStu);
            }

            return result;

        } catch (SQLException | IllegalStateException e) {
            throw new StudentException("Unable to get details: " + e.getMessage());
        }
    }

    @Override
    public void getStudentById(int id) throws StudentException {

        String studentById = "SELECT * FROM students WHERE id = ?";

        try (var conn = DBConnection.getInstance().getConnection();
             var ps = conn.prepareStatement(studentById)) {

            ps.setInt(1, id);

            try (var rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println(
                            rs.getInt("id") + " "
                            + rs.getString("name") + " "
                            + rs.getString("course") + " "
                            + rs.getString("email")
                    );

                } else {
                    throw new StudentException("Student not found");
                }
            }

        } catch (SQLException | IllegalStateException e) {
            throw new StudentException("Couldn't find details: " + e.getMessage());
        }
    }

    @Override
    public void updateStudentById(int id, String name) throws StudentException {

        String updateStudent = "UPDATE students SET name = ? WHERE id = ?";

        try (var conn = DBConnection.getInstance().getConnection();
             var ps = conn.prepareStatement(updateStudent)) {

            ps.setString(1, name);
            ps.setInt(2, id);

            var rows = ps.executeUpdate();

            if (rows == 0) {
                throw new StudentException("Student not found");
            } else {
                System.out.println("Updated student: " + id + " " + name);
            }

        } catch (SQLException | IllegalStateException e) {
            throw new StudentException("Couldn't update details: " + e.getMessage());
        }
    }

    @Override
    public void delteStudentById(int id) throws StudentException {

        String deleteStudent = "DELETE FROM students WHERE id = ?";

        try (var conn = DBConnection.getInstance().getConnection();
             var ps = conn.prepareStatement(deleteStudent)) {

            ps.setInt(1, id);

            var rows = ps.executeUpdate();

            if (rows == 0) {
                throw new StudentException("Student not found");
            } else {
                System.out.println("Deleted student ID: " + id);
            }

        } catch (SQLException | IllegalStateException e) {
            throw new StudentException("Couldn't delete student: " + e.getMessage());
        }
    }

    // Single student registration used by each Callable task

    private RegistrationResult registerStudent(Student student) {

        var threadName = Thread.currentThread().getName();

        try (var con = DBConnection.getInstance().getConnection();
             var ps = con.prepareStatement(dataInsert)) {

            ps.setString(1, student.name());
            ps.setString(2, student.course());
            ps.setString(3, student.email());

            var rows = ps.executeUpdate();

            if (rows > 0) {
                return new RegistrationResult(
                        student.name(),
                        true,
                        "Registered successfully",
                        threadName
                );
            }

            return new RegistrationResult(
                    student.name(),
                    false,
                    "Registration failed",
                    threadName
            );

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                return new RegistrationResult(
                        student.name(),
                        false,
                        "Duplicate email",
                        threadName
                );
            }

            return new RegistrationResult(
                    student.name(),
                    false,
                    "Database error: " + e.getMessage(),
                    threadName
            );

        } catch (IllegalStateException e) {

            return new RegistrationResult(
                    student.name(),
                    false,
                    "Connection error: " + e.getMessage(),
                    threadName
            );
        }
    }

    // Bulk student registration using ExecutorService

    @Override
    public List<RegistrationResult> registerStudents(List<Student> students)
            throws StudentException {

        var results = new ArrayList<RegistrationResult>();

        var futures = new ArrayList<Future<RegistrationResult>>();

        var executor = Executors.newFixedThreadPool(3);

        try {

            System.out.println("Starting Student Registration...\n");

            for (var student : students) {

                Callable<RegistrationResult> task = () -> registerStudent(student);

                var future = executor.submit(task);

                futures.add(future);
            }

            executor.shutdown();

            for (var future : futures) {

                var result = future.get();

                results.add(result);

                System.out.println(
                        result.threadName() + ": "
                        + result.studentName() + " - "
                        + result.message()
                );
            }

            return results;

        } catch (InterruptedException e) {

            executor.shutdownNow();
            Thread.currentThread().interrupt();

            throw new StudentException("Registration process interrupted");

        } catch (ExecutionException e) {

            executor.shutdownNow();

            throw new StudentException("Task execution failed: " + e.getMessage());

        } finally {

            if (!executor.isTerminated()) {
                executor.shutdown();
            }
        }
    }
}
