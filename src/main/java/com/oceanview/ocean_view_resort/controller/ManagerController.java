package com.oceanview.ocean_view_resort.controller;

import com.oceanview.ocean_view_resort.repository.GuestRepository;
import com.oceanview.ocean_view_resort.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/manager")
public class ManagerController {

    @Autowired
    private GuestRepository guestRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    
    @GetMapping("/dashboard")
    public String dashboard() {
        return "manager/dashboard";
    }

  
    @GetMapping("/guests")
    public String viewGuests(Model model) {
        model.addAttribute("guests", guestRepository.findAll());
        return "manager/guests";
    }

  
    @GetMapping("/reservations")
    public String viewReservations(Model model) {
        model.addAttribute("reservations", reservationRepository.findAll());
        return "manager/reservations";
    }
}