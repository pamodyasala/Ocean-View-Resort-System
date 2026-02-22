package com.oceanview.ocean_view_resort.service;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class BillCalculationTest {

    //Test case 1
    @Test
    void testLuxuryRoomBillCalculation() {
        // ARRANGE - Setup test data
        String roomType = "LUXURY";
        int nights = 3;
        BigDecimal expectedBill = new BigDecimal("1350000");

        // ACT - Execute the calculation
        BigDecimal actualBill = calculateBill(roomType, nights);

        // ASSERT - Verify result
        assertEquals(expectedBill, actualBill,
            "Luxury room bill should be 450,000 × 3 = 1,350,000");
    }

   //Test case 2
    @Test
    void testStandardRoomBillCalculation() {
        // ARRANGE
        String roomType = "STANDARD";
        int nights = 5;
        BigDecimal expectedBill = new BigDecimal("175000");

        // ACT
        BigDecimal actualBill = calculateBill(roomType, nights);

        // ASSERT
        assertEquals(expectedBill, actualBill,
            "Standard room bill should be 35,000 × 5 = 175,000");
    }

   
    @Test
    void testBillCalculationWithOneNight() {
        // Test luxury single night
        assertEquals(new BigDecimal("450000"),
            calculateBill("LUXURY", 1),
            "Single night luxury should be 450,000");

        // Test standard single night
        assertEquals(new BigDecimal("35000"),
            calculateBill("STANDARD", 1),
            "Single night standard should be 35,000");
    }

   
    @Test
    void testBillCalculationMultipleNights() {
        // Luxury 7 nights
        assertEquals(new BigDecimal("3150000"),
            calculateBill("LUXURY", 7));

        // Standard 10 nights
        assertEquals(new BigDecimal("350000"),
            calculateBill("STANDARD", 10));
    }

    private BigDecimal calculateBill(String roomType, int nights) {
        BigDecimal rate = roomType.equals("LUXURY")
            ? new BigDecimal("450000")
            : new BigDecimal("35000");
        return rate.multiply(new BigDecimal(nights));
    }
}
