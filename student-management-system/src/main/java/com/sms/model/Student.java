package com.sms.model;

/**
 * JavaBean for one student. Spring MVC fills it automatically from form fields
 * (field name in the HTML form = property name here).
 * Note: "password" holds the plain password coming from the form; the controller
 * replaces it with the SHA-256 hash before saving. From the DB it holds the hash.
 */
public class Student {
    private int studentId;
    private String name;
    private int age;
    private String gender;
    private String email;
    private String mobile;
    private String course;
    private String address;
    private String username;
    private String password;

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
