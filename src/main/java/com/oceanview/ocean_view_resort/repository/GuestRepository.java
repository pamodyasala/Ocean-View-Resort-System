package com.oceanview.ocean_view_resort.repository;

import com.oceanview.ocean_view_resort.model.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}