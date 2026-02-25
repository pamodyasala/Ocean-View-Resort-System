package com.oceanview.ocean_view_resort.repository;

import com.oceanview.ocean_view_resort.model.Guest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
class GuestRepositoryTest {

    @Autowired
    private GuestRepository guestRepository;

    @Test
    void testSaveAndRetrieveGuest() {
       
        Guest guest = new Guest();
        guest.setFullName("John Smith");
        guest.setCountry("United States");
        guest.setAge(35);
        guest.setGender("Male");
        guest.setContactNumber("+1-555-0123");
        guest.setAddress("123 Main Street, New York, NY 10001");

        
        Guest savedGuest = guestRepository.save(guest);

        
        assertNotNull(savedGuest.getGuestId(),
            "Guest ID should be auto-generated");
        assertEquals("John Smith", savedGuest.getFullName());
        assertEquals("United States", savedGuest.getCountry());
        assertEquals(35, savedGuest.getAge());
        assertEquals("Male", savedGuest.getGender());
        assertEquals("+1-555-0123", savedGuest.getContactNumber());
        assertTrue(savedGuest.getAddress().contains("New York"));

        
        Guest retrievedGuest = guestRepository
            .findById(savedGuest.getGuestId())
            .orElse(null);

       
        assertNotNull(retrievedGuest, "Guest should be retrievable");
        assertEquals(savedGuest.getGuestId(), retrievedGuest.getGuestId());
        assertEquals("John Smith", retrievedGuest.getFullName());
    }

}
