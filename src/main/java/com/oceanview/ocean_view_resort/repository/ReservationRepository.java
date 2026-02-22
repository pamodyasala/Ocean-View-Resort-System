package com.oceanview.ocean_view_resort.repository;

import com.oceanview.ocean_view_resort.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByGuest_GuestId(Long guestId);
}