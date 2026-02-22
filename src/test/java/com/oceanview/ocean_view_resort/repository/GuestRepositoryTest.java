package com.oceanview.ocean_view_resort.repository;

import com.oceanview.ocean_view_resort.model.Guest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;

/**
 * TDD TEST CASE 3: Guest Repository Save and Retrieve
 * 
 * Test Rationale:
 * Verifies that guest data is correctly persisted to database and can be
 * retrieved. Data integrity is critical for customer records.
 * 
 * TDD Approach:
 * 1. RED: Test written BEFORE implementing Guest entity JPA mappings
 * 2. GREEN: Added @Entity, @Id, @GeneratedValue annotations to Guest class
 * 3. REFACTOR: Optimized entity relationships and column types
 * 
 * @DataJpaTest automatically configures H2 in-memory database for testing
 */
@DataJpaTest
class GuestRepositoryTest {

    @Autowired
    private GuestRepository guestRepository;

    /**
     * TEST CASE 3: Save and Retrieve Guest
     * Test Data: Full guest record with all 7 fields
     * Expected: Guest saved with auto-generated ID and all data intact
     */
    @Test
    void testSaveAndRetrieveGuest() {
        // ARRANGE - Create a guest
        Guest guest = new Guest();
        guest.setFullName("John Smith");
        guest.setCountry("United States");
        guest.setAge(35);
        guest.setGender("Male");
        guest.setContactNumber("+1-555-0123");
        guest.setAddress("123 Main Street, New York, NY 10001");

        // ACT - Save to database
        Guest savedGuest = guestRepository.save(guest);

        // ASSERT - Verify saved correctly
        assertNotNull(savedGuest.getGuestId(),
            "Guest ID should be auto-generated");
        assertEquals("John Smith", savedGuest.getFullName());
        assertEquals("United States", savedGuest.getCountry());
        assertEquals(35, savedGuest.getAge());
        assertEquals("Male", savedGuest.getGender());
        assertEquals("+1-555-0123", savedGuest.getContactNumber());
        assertTrue(savedGuest.getAddress().contains("New York"));

        // ACT - Retrieve from database
        Guest retrievedGuest = guestRepository
            .findById(savedGuest.getGuestId())
            .orElse(null);

        // ASSERT - Verify retrieval
        assertNotNull(retrievedGuest, "Guest should be retrievable");
        assertEquals(savedGuest.getGuestId(), retrievedGuest.getGuestId());
        assertEquals("John Smith", retrievedGuest.getFullName());
    }

    /**
     * Test Multiple Guests
     */
    @Test
    void testSaveMultipleGuests() {
        // Create and save multiple guests
        Guest guest1 = new Guest();
        guest1.setFullName("Alice Johnson");
        guest1.setCountry("Canada");
        guest1.setAge(28);
        guest1.setGender("Female");
        guest1.setContactNumber("+1-555-0456");
        guest1.setAddress("456 Oak Ave");

        Guest guest2 = new Guest();
        guest2.setFullName("Bob Wilson");
        guest2.setCountry("United Kingdom");
        guest2.setAge(42);
        guest2.setGender("Male");
        guest2.setContactNumber("+44-20-1234");
        guest2.setAddress("789 King St");

        guestRepository.save(guest1);
        guestRepository.save(guest2);

        // Verify count
        assertEquals(2, guestRepository.count(),
            "Should have 2 guests in database");
    }

    /**
     * Test Guest Update
     */
    @Test
    void testUpdateGuest() {
        // Create and save guest
        Guest guest = new Guest();
        guest.setFullName("Test User");
        guest.setCountry("India");
        guest.setAge(30);
        guest.setGender("Male");
        guest.setContactNumber("+91-1234567890");
        guest.setAddress("Test Address");
        
        Guest saved = guestRepository.save(guest);

        // Update guest
        saved.setContactNumber("+91-9876543210");
        Guest updated = guestRepository.save(saved);

        // Verify update
        assertEquals("+91-9876543210", updated.getContactNumber());
        assertEquals(saved.getGuestId(), updated.getGuestId(),
            "ID should remain the same after update");
    }

    /**
     * Test Delete Guest
     */
    @Test
    void testDeleteGuest() {
        // Create and save guest
        Guest guest = new Guest();
        guest.setFullName("Delete Me");
        guest.setCountry("Test");
        guest.setAge(25);
        guest.setGender("Female");
        guest.setContactNumber("000-000-0000");
        guest.setAddress("Delete Address");
        
        Guest saved = guestRepository.save(guest);
        Long guestId = saved.getGuestId();

        // Delete guest
        guestRepository.deleteById(guestId);

        // Verify deletion
        assertFalse(guestRepository.findById(guestId).isPresent(),
            "Guest should be deleted");
    }
}
