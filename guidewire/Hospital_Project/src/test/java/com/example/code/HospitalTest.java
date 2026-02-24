package com.example.code;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class HospitalTest {

    @Test
    void testGetPatient_id() {
        Hospital h = new Hospital(101, "John Doe", "2026-02-24", "10:00 AM");
        assertEquals(101, h.getPatient_id());
    }

    @Test
    void testSetPatient_id() {
        Hospital h = new Hospital(0, "", "", "");
        h.setPatient_id(202);
        assertEquals(202, h.getPatient_id());
    }

    @Test
    void testGetPatient_name() {
        Hospital h = new Hospital(101, "John Doe", "2026-02-24", "10:00 AM");
        assertEquals("John Doe", h.getPatient_name());
    }

    @Test
    void testSetPatient_name() {
        Hospital h = new Hospital(0, "", "", "");
        h.setPatient_name("Jane Smith");
        assertEquals("Jane Smith", h.getPatient_name());
    }

    @Test
    void testGetDoj() {
        Hospital h = new Hospital(101, "John Doe", "2026-02-24", "10:00 AM");
        assertEquals("2026-02-24", h.getDoj());
    }

    @Test
    void testSetDoj() {
        Hospital h = new Hospital(0, "", "", "");
        h.setDoj("2026-03-01");
        assertEquals("2026-03-01", h.getDoj());
    }

    @Test
    void testGetSlot_time() {
        Hospital h = new Hospital(101, "John Doe", "2026-02-24", "10:00 AM");
        assertEquals("10:00 AM", h.getSlot_time());
    }

    @Test
    void testSetSlot_time() {
        Hospital h = new Hospital(0, "", "", "");
        h.setSlot_time("11:30 AM");
        assertEquals("11:30 AM", h.getSlot_time());
    }
}
