package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DestilleringTest {

    Mark mark;
    MaltBatch maltBatch;
    Medarbejder medarbejder;


    @BeforeEach
    void setUp() {
        mark = new Mark(1, "Lars' mark");
        maltBatch = new MaltBatch(6, "Byg", LocalDate.of(2019, 10, 10), mark);
        medarbejder = new Medarbejder(7, "Snævar");
    }

    //Destillering Constructor
    @Test
    void opretDestilleringConstructor_TC1() {
        Destillering d1 = new Destillering(10, LocalDate.of(2019, 10, 10),
                LocalDate.of(2020, 10, 10),
                300, 50, "Egetræ", "Smuk duft", maltBatch, medarbejder);

        assertEquals(10, d1.getNewMakeNr());
        assertEquals(LocalDate.of(2019, 10, 10), d1.getStartDato());
        assertEquals(LocalDate.of(2020, 10, 10), d1.getSlutDato());
        assertEquals(300, d1.getMængdeLiter());
        assertEquals(50, d1.getAlkoholprocent());
        assertEquals("Egetræ", d1.getRygemateriale());
        assertEquals("Smuk duft", d1.getKommentar());
        assertEquals(maltBatch, d1.getMaltBatch());
        assertEquals(medarbejder, d1.getMedarbejder());
    }

    @Test
    void opretDestilleringConstructor_TC2() {
        Destillering d1 = new Destillering(10, LocalDate.of(2019, 10, 10),
                LocalDate.of(2020, 10, 10),
                300, 50, null, "Smuk duft", maltBatch, medarbejder);
        assertNull(d1.getRygemateriale());
    }

    @Test
    void opretDestilleringConstructor_TC3() {
        Destillering d1 = new Destillering(10, LocalDate.of(2019, 10, 10),
                LocalDate.of(2020, 10, 10),
                300, 50, "Egetræ", null, maltBatch, medarbejder);
        assertNull(d1.getKommentar());
    }

    @Test
    void opretDestilleringConstructor_TC4() {
        Destillering d1 = new Destillering(10, LocalDate.of(2019, 10, 10),
                LocalDate.of(2020, 10, 10),
                300, 50, null, null, maltBatch, medarbejder);
        assertNull(d1.getRygemateriale());
        assertNull(d1.getKommentar());
    }
}