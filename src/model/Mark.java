package model;

import java.io.Serializable;

public class Mark implements Serializable {
    private final int markId;
    private final String navn;

    public Mark(int markId, String navn) {
        this.markId = markId;
        this.navn = navn;
    }

    public int getMarkId() {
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
