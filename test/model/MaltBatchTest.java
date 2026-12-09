package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MaltBatchTest {
    Mark mark;
    LocalDate HØSTDATO = LocalDate.of(2026, 11, 1);


    @BeforeEach
    void setUp() {
        mark = new Mark(1, "Lars' mark");
    }

    //MaltBatch Conctructor
    @Test
    void opretMaltBatchConstructor_TC1() {
        MaltBatch m1 = new MaltBatch(78,"Byg", HØSTDATO, mark);

        assertEquals(78, m1.getBatchId());
        assertEquals("Byg", String.valueOf(m1.getKornsort()));
        assertEquals(HØSTDATO, m1.getHøstDato());
        assertEquals(mark, m1.getMark());
    }

}





