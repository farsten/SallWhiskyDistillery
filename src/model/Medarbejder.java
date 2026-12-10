package model;

import java.io.Serializable;

public class Medarbejder implements Serializable, HarId {
    private final int medarbejderId;
    private final String navn;

    public Medarbejder(int medarbejderId, String navn) {
        this.medarbejderId = medarbejderId;
        this.navn = navn;
    }

    @Override
    public int getId() {
        return medarbejderId;
    }

    public String getNavn() {
        return navn;
    }

    @Override
    public String toString() {
        return "ID: " + medarbejderId +
                ", navn: " + navn ;
    }
}
