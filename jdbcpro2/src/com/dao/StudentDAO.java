package com.dao;

import java.util.List;

import com.exception.StudentException;
import com.model.Student;
import com.model.RegistrationResult;

public sealed interface StudentDAO permits StudentDAOImpl {

    public void addStudent(Student student) throws StudentException;

    public List<Student> getAllStudents() throws StudentException;

    public void getStudentById(int id) throws StudentException;

    public void updateStudentById(int id, String name) throws StudentException;

    public void delteStudentById(int id) throws StudentException;

    public List<RegistrationResult> registerStudents(List<Student> students)
            throws StudentException;
}