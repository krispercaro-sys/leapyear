package com.apps;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeapyearTest {

    @Test
    void testIsLeapYear_NegativeValue_ReturnIllegalArgumentExceptions() {
        int year = -10;

       LeapYear leapYear = new LeapYear(year);

       assertThrows(IllegalArgumentException.class,
            () -> leapYear.isLeapYear());
    }

    @Test
    void testIsLeapYear_DivisibleBy400_ReturnLeapYear() {
        int year = 2000;

        assertTrue(new LeapYear(year).isLeapYear());
    }

    @Test
    void testIsLeapYear_DivisibleBy100Not400_ReturnNotLeapYear() {
        int year = 1900;

        assertFalse(new LeapYear(year).isLeapYear());
    }

    @Test
    void testIsLeapYear_DivisibleBy4Not100_ReturnLeapYear() {
        int year = 2016;

        assertTrue(new LeapYear(year).isLeapYear());
    }

    @Test
    void testIsLeapYear_NotDivisibleBy4_ReturnNotLeapYear() {
        int year = 2017;

        assertFalse(new LeapYear(year).isLeapYear());
    }


}