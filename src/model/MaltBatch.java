package model;

import java.io.Serializable;
import java.time.LocalDate;

public class MaltBatch implements Serializable {
    private final int batchId;
    private final String kornsort;
    private final LocalDate høstDato;

    private final Mark mark;

    public MaltBatch(int batchId, String kornsort, LocalDate høstDato, Mark mark) {
        this.batchId = batchId;
        this.kornsort = kornsort;
        this.høstDato = høstDato;
        this.mark = mark;
    }

    public int getBatchId() {
        return batchId;
    }

    public String getKornsort() {
        return kornsort;
    }

    public LocalDate getHøstDato() {
        return høstDato;
    }

    public Mark getMark() {
        return mark;
    }

    @Override
    public String toString() {
        return "ID: " + batchId +
                ", " + kornsort +
                ", " + høstDato + ", " + mark;
    }
}
