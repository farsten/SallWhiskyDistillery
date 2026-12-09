package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class WhiskyTest {

    Blanding blanding;
    LocalDate tid;

    @BeforeEach
    void setUp() {
        tid = LocalDate.of(2004, 7, 11); //beskrivelse, vandliter samt kilde er irrelevant for testen
        blanding = new Blanding(1, tid, "Muld", 50, null, null, null);
    }


    //Whisky Constructor
    @Test
    void opretWhiskyConstructor_TC1() {
        Whisky whisky = new Whisky(1, 2, tid.plusDays(5), 0.5, blanding);

        assertEquals(1, whisky.getWhiskyId());
        assertEquals(2, whisky.getFlaskeNr());
        assertEquals(LocalDate.of(2004, 7, 16), whisky.getTappeDato());
        assertEquals(0.5, whisky.getLiter());
        assertEquals(blanding, whisky.getBlanding());

    }


}