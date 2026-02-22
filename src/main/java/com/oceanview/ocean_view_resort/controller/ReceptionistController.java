package com.oceanview.ocean_view_resort.controller;

import com.oceanview.ocean_view_resort.model.Guest;
import com.oceanview.ocean_view_resort.model.Reservation;
import com.oceanview.ocean_view_resort.repository.GuestRepository;
import com.oceanview.ocean_view_resort.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
@RequestMapping("/receptionist")
public class ReceptionistController {

    @Autowired
    private GuestRepository guestRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "receptionist/dashboard";
    }

  
    @GetMapping("/guests/register")
    public String registerGuestForm(Model model) {
        model.addAttribute("guest", new Guest());
        return "receptionist/register-guest";
    }

    @PostMapping("/guests/register")
    public String registerGuest(@ModelAttribute Guest guest) {
        guestRepository.save(guest);
        return "redirect:/receptionist/dashboard";
    }

 
    @GetMapping("/reservations/add")
    public String addReservationForm(Model model) {
        model.addAttribute("reservation", new Reservation());
        model.addAttribute("guests", guestRepository.findAll());
        return "receptionist/add-reservation";
    }

    @PostMapping("/reservations/add")
    public String addReservation(
        @RequestParam Long guestId,
        @RequestParam String roomType,
        @RequestParam int nights,
        @RequestParam String checkInDate,
        @RequestParam String checkOutDate) {

    Reservation reservation = new Reservation();

    Guest guest = guestRepository.findById(guestId)
            .orElseThrow(() -> new RuntimeException("Guest not found"));
    reservation.setGuest(guest);
    reservation.setRoomType(roomType);
    reservation.setNights(nights);
    reservation.setCheckInDate(LocalDate.parse(checkInDate));
    reservation.setCheckOutDate(LocalDate.parse(checkOutDate));
    reservation.setStatus("CONFIRMED");

    //Bill
    BigDecimal rate = roomType.equals("LUXURY")
            ? new BigDecimal("450000")
            : new BigDecimal("35000");
    reservation.setTotalBill(rate.multiply(new BigDecimal(nights)));

    Reservation saved = reservationRepository.save(reservation);
    return "redirect:/receptionist/reservations/bill/" + saved.getReservationId();
}

    @GetMapping("/reservations")
    public String viewReservations(Model model) {
        model.addAttribute("reservations", reservationRepository.findAll());
        return "receptionist/reservations";
    }

    
    @GetMapping("/reservations/cancel/{id}")
    public String cancelReservation(@PathVariable Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
        reservation.setStatus("CANCELLED");
        reservationRepository.save(reservation);
        return "redirect:/receptionist/reservations";
    }

   // Bill print
    @GetMapping("/reservations/bill/{id}")
    public String printBill(@PathVariable Long id, Model model) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
        model.addAttribute("reservation", reservation);

        BigDecimal rate = reservation.getRoomType().equals("LUXURY")
                ? new BigDecimal("450000")
                : new BigDecimal("35000");
        model.addAttribute("ratePerNight", rate);

        return "receptionist/bill";
    }
}