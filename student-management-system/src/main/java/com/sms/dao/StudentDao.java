package com.sms.dao;

import com.sms.model.Student;
import java.util.List;

public interface StudentDao {
    void save(Student student);                                   // Create
    List<Student> findAll();                                      // Read (all)
    Student findById(int studentId);                              // Read (one)
    Student findByUsername(String username);                      // used by login
    void update(Student student);                                 // Update (admin: all editable fields)
    void updateContact(int studentId, String mobile, String address); // Update (student: mobile + address only)
    void delete(int studentId);                                   // Delete
    boolean usernameExists(String username);
    boolean emailExists(String email, int excludeStudentId);      // excludeStudentId = 0 when adding a new student
}
