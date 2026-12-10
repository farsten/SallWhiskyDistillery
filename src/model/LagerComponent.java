package model;

import java.io.Serializable;
import java.util.ArrayList;

//serializable fordi hele lageret gemmes i storage.ser filen
public interface LagerComponent extends Serializable {

    int getAntalPladser();

    ArrayList<Lagerplacering> getLedigePladser();
}
