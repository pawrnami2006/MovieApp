package com.ty.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Shows the registration form. URL: GET /register
     */
    @GetMapping
    public String showRegistrationForm(Model model) {
        // Pass an empty User object to the form
        model.addAttribute("user", new User());
        return "register"; // Maps to src/main/resources/templates/register.html
    }

    /**
     * Handles the form submission and saves the new user. URL: POST /register
     */
    @PostMapping
    public String registerUser(@ModelAttribute("user") User user) {
        
        // 1. Set the default role and enable the account
        user.setRole("ROLE_USER"); 
        user.setEnabled(true);

        // 2. Encode the password before saving (CRITICAL)
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        // 3. Save the new user
        userRepository.save(user);

        // Redirect to the login page after registration
        return "redirect:/login?registered"; 
    }
}
