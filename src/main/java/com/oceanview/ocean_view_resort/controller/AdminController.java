package com.oceanview.ocean_view_resort.controller;

import com.oceanview.ocean_view_resort.model.User;
import com.oceanview.ocean_view_resort.repository.GuestRepository;
import com.oceanview.ocean_view_resort.repository.ReservationRepository;
import com.oceanview.ocean_view_resort.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GuestRepository guestRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    
    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    
    @GetMapping("/users")
    public String viewUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "admin/users";
    }

 
    @GetMapping("/users/register")
    public String registerUserForm(Model model) {
        model.addAttribute("user", new User());
        return "admin/register-user";
    }

    @PostMapping("/users/register")
    public String registerUser(@ModelAttribute User user) {
        userRepository.save(user);
        return "redirect:/admin/users";
    }

  
    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/admin/users";
    }

    
    @GetMapping("/guests")
    public String viewGuests(Model model) {
        model.addAttribute("guests", guestRepository.findAll());
        return "admin/guests";
    }

    
    @GetMapping("/reservations")
    public String viewReservations(Model model) {
        model.addAttribute("reservations", reservationRepository.findAll());
        return "admin/reservations";
    }
}