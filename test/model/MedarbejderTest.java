package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MedarbejderTest {
    //Medarbejder Constructor
    @Test
    void opretMedarbejderConstructor() {
        Medarbejder m1 = new Medarbejder(1, "Snævar");

        assertEquals(1, m1.getMedarbejderId());
        assertEquals("Snævar", m1.getNavn());
    }
}