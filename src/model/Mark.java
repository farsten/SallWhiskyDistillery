package model;

import java.io.Serializable;

public class Mark implements Serializable, HarId {
    private final int markId;
    private final String navn;

    public Mark(int markId, String navn) {
        this.markId = markId;
        this.navn = navn;
    }

    @Override
    public int getId() {
        return markId;
    }

    public String getNavn() {
        return navn;
    }

    @Override
    public String toString() {
        return "Mark (" + "ID: " + markId +
                ", " + navn + ")";
    }
}
