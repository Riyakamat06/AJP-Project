package com.sms.controller;

import com.sms.dao.StudentDao;
import com.sms.model.Student;
import com.sms.util.PasswordUtil;
import com.sms.util.ValidationUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/** All administrator pages. Access is restricted by AuthFilter (/admin/* needs role ADMIN). */
@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private StudentDao studentDao;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("total", studentDao.findAll().size());
        return "adminDashboard";
    }

    // READ - list all students
    @GetMapping("/students")
    public String list(Model model) {
        model.addAttribute("students", studentDao.findAll());
        return "studentList";
    }

    // READ - one student
    @GetMapping("/students/view/{id}")
    public String view(@PathVariable("id") int id, Model model) {
        Student s = studentDao.findById(id);
        if (s == null) {
            return "redirect:/admin/students";
        }
        model.addAttribute("student", s);
        return "studentView";
    }

    // CREATE
    @GetMapping("/students/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "studentForm";
    }

    @PostMapping("/students/add")
    public String add(@ModelAttribute("student") Student student, BindingResult result, Model model) {
        String error = ValidationUtil.validateStudent(student, true);
        if (error == null && studentDao.usernameExists(student.getUsername())) {
            error = "Username is already taken.";
        }
        if (error == null && studentDao.emailExists(student.getEmail(), 0)) {
            error = "Email is already registered.";
        }
        if (error != null) {
            model.addAttribute("error", error);
            return "studentForm";
        }
        student.setPassword(PasswordUtil.hash(student.getPassword()));
        studentDao.save(student);
        return "redirect:/admin/students?msg=added";
    }

    // UPDATE
    @GetMapping("/students/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Student s = studentDao.findById(id);
        if (s == null) {
            return "redirect:/admin/students";
        }
        model.addAttribute("student", s);
        return "studentForm";
    }

    @PostMapping("/students/update")
    public String update(@ModelAttribute("student") Student student, BindingResult result, Model model) {
        String error = ValidationUtil.validateStudent(student, false);
        if (error == null && studentDao.emailExists(student.getEmail(), student.getStudentId())) {
            error = "Email is already used by another student.";
        }
        if (error != null) {
            model.addAttribute("error", error);
            return "studentForm";
        }
        studentDao.update(student);
        return "redirect:/admin/students?msg=updated";
    }

    // DELETE (POST, so a link or page refresh cannot delete by accident)
    @PostMapping("/students/delete/{id}")
    public String delete(@PathVariable("id") int id) {
        studentDao.delete(id);
        return "redirect:/admin/students?msg=deleted";
    }
}
