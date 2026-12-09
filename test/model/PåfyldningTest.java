package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PåfyldningTest {

    Destillering  destillering;
    Fad fad;

    LocalDate start = LocalDate.of(2019, 10, 10);
    LocalDate slut = LocalDate.of(2020, 10, 10);

    @BeforeEach
    void setUp() { //leverandør, maltbatch og medarbejder er irrelevant i dette scenarie, så det er null i testen her
        destillering = new Destillering(1, start, slut, 300, 50,
                "Egetræ", "Smuk duft", null, null);
        fad = new Fad(1, 200, "Postnord", null);
    }

    @Test
    void opretPåfyldningConstructor() {

        Påfyldning p1 = new Påfyldning(1, slut, fad, 23, 48, destillering);

        assertEquals(1, p1.getPåfyldningId());
        assertEquals(slut, p1.getDato());
        assertEquals(fad, p1.getFad());
        assertEquals(23, p1.getLiter());
        assertEquals(48, p1.getAlkoholprocent());
        assertEquals(destillering, p1.getDestillering());
    }
}