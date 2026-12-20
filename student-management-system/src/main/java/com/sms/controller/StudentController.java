package com.sms.controller;

import com.sms.dao.StudentDao;
import com.sms.model.Student;
import com.sms.util.ValidationUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;

/**
 * Student pages. The student's ID ALWAYS comes from the session (set at login),
 * never from the URL or form, so a student can only see / change their own record.
 */
@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentDao studentDao;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Student s = studentDao.findById((Integer) session.getAttribute("userId"));
        if (s == null) {
            return "redirect:/logout";   // record was deleted by admin
        }
        model.addAttribute("student", s);
        return "studentDashboard";
    }

    // View profile
    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        Student s = studentDao.findById((Integer) session.getAttribute("userId"));
        if (s == null) {
            return "redirect:/logout";
        }
        model.addAttribute("student", s);
        return "studentProfile";
    }

    // Update profile: only mobile and address are accepted; everything else cannot be changed here.
    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam("mobile") String mobile,
                                @RequestParam("address") String address,
                                HttpSession session, Model model) {
        int id = (Integer) session.getAttribute("userId");
        String error = ValidationUtil.validateContact(mobile, address);
        if (error != null) {
            Student s = studentDao.findById(id);
            model.addAttribute("student", s);
            model.addAttribute("error", error);
            return "studentProfile";
        }
        studentDao.updateContact(id, mobile, address);
        return "redirect:/student/profile?msg=updated";
    }
}
