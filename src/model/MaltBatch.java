package model;

import java.io.Serializable;
import java.time.LocalDate;

public class MaltBatch implements Serializable, HarId {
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

    @Override
    public int getId() {
        return batchId;
    }

    public String getKornsort() {
        return kornsort;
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
