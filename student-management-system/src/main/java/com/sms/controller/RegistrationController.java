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
import org.springframework.web.bind.annotation.PostMapping;

/** Student self-registration (Spring MVC). */
@Controller
public class RegistrationController {

    @Autowired
    private StudentDao studentDao; // injected by Spring (bean defined in applicationContext.xml)

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";                       // -> /WEB-INF/views/register.jsp
    }

    // BindingResult is required so a non-numeric age does not crash the request; validation below catches it.
    @PostMapping("/register")
    public String register(@ModelAttribute("student") Student student, BindingResult result, Model model) {
        String error = ValidationUtil.validateStudent(student, true);
        if (error == null && studentDao.usernameExists(student.getUsername())) {
            error = "Username is already taken.";
        }
        if (error == null && studentDao.emailExists(student.getEmail(), 0)) {
            error = "Email is already registered.";
        }
        if (error != null) {
            model.addAttribute("error", error);
            return "register";
        }
        student.setPassword(PasswordUtil.hash(student.getPassword())); // store only the hash
        studentDao.save(student);
        return "redirect:/login?msg=registered";
    }
}
