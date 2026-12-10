package gui;

import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.layout.GridPane;

public abstract class FormularLeaf extends GridPane implements OpdaterbarComponent {

    public FormularLeaf() {
        setPadding(new Insets(20));
        setHgap(10);
        setVgap(10);
    }

    @Override
    public abstract void opdater();

    // Overskriftens farve, tykkelse og størrelse
    public Label opretOverskrift(String tekst) {
        Label overskrift = new Label(tekst);
        overskrift.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");
        return overskrift;
    }

    //Tjek af tomme felter
    //TextField og TextArea
    public boolean erTom(TextInputControl felt) {
        return felt.getText().isBlank();
    }

    public boolean erTom(DatePicker felt) {
        return felt.getValue() == null;
    }

    //virker for alle ComboBoxe
    public <T> boolean erTom(ComboBox<T> felt) {
        return felt.getValue() == null;
    }

    //Indlæsning af tal
    //null hvis det ikke er et tal
    public Integer læsHeltal(TextField felt, String feltNavn) {
        try {
            return Integer.parseInt(felt.getText().trim());
        } catch (NumberFormatException e) {
            GuiAlert.visFejl("'" + feltNavn + "' skal være et heltal", "Indtast et helt tal");
            return null;
        }
    }

    //både komma og punktum
    public Double læsDecimaltal(TextField felt, String feltNavn) {
        String tekst = felt.getText().trim().replace(',', '.');
        try {
            return Double.parseDouble(tekst);
        } catch (NumberFormatException e) {
            GuiAlert.visFejl("'" + feltNavn + "' skal være et tal", "Indtast et tal");
            return null;
        }
    }

    //Rydning af felter
    public void ryd(TextInputControl felt) {
        felt.clear();
    }

    public void ryd(DatePicker felt) {
        felt.setValue(null);
    }

    public <T> void ryd(ComboBox<T> felt) {
        felt.setValue(null);
    }
}
