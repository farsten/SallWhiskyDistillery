package gui;

import controller.Controller;
import javafx.scene.control.*;
import model.Destillering;
import model.Fad;
import model.Påfyldning;

import java.time.LocalDate;

public class RegistrérPåfyldningPane extends FormularLeaf {
    ComboBox<Destillering> cbDestillering;
    ComboBox<Fad> cbFad;
    DatePicker dpPåfyldningsdato;
    TextField txfAntalLiter;
    TextField txfAlkoProcent;
    ListView<Påfyldning> lvwRegisteredePåfyldninger;

    public RegistrérPåfyldningPane() {
        initContent();
    }

    private void initContent() {
        //overskrift og infobesked
        Label lblRegistrérPåfyldning = opretOverskrift("Registrér påfyldning");
        add(lblRegistrérPåfyldning, 0, 0);
        Label lblInfo = new Label("Vælg en eksisterende destillering og det fad, der skal hældes på.");
        add(lblInfo, 0, 1, 2, 1);

        //Labels for destillering, fad, påfyldningsdato, antal liter og alkoholprocent samt registrerede påfyldninger
        Label lblDestillering = new Label("Destillering (New Make)   (*)");
        Label lblFad = new Label("Fad   (*)");
        Label lblPåfyldningsdato = new Label("Påfyldningsdato   (*)");
        Label lblAntalLiter = new Label("Antal liter   (*)");
        Label lblAlkoProcent = new Label("Alkoholprocent (%)   (*)");
        Label lblRegistreredePåfyldnigner = opretOverskrift("Registrerede påfyldninger");
        add(lblDestillering, 0, 3);
        add(lblFad, 0, 5);
        add(lblPåfyldningsdato, 1, 7);
        add(lblAntalLiter, 0, 7);
        add(lblAlkoProcent, 0, 9);
        add(lblRegistreredePåfyldnigner, 5, 0);

        //Textfelter, ComboBoxes og DatePicker for destillering, fad, påfyldningsdato, antal liter og alkoholprocent samt listview over registrerede påfyldninger
        cbDestillering = new ComboBox<>();
        cbFad = new ComboBox<>();
        dpPåfyldningsdato = new DatePicker();
        txfAntalLiter = new TextField();
        txfAlkoProcent = new TextField();
        lvwRegisteredePåfyldninger = new ListView<>();
        add(cbDestillering, 0, 4, 3, 1);
        cbDestillering.setPrefWidth(300);
        add(cbFad, 0, 6, 3, 1);
        cbFad.setPrefWidth(300);
        add(dpPåfyldningsdato, 1, 8);
        add(txfAntalLiter, 0, 8);
        add(txfAlkoProcent, 0, 10);
        add(lvwRegisteredePåfyldninger, 4, 1, 3, 12);
        lvwRegisteredePåfyldninger.setPrefSize(500, 400);


        //Button for registrering
        Button btnRegistrér = new Button("Registrér");
        add(btnRegistrér, 3, 11);
        btnRegistrér.setOnAction(event -> registrérPåfyldningAction());
        opdater();
    }

    @Override
    public void opdater() {
        updateFadComboBox();
        updateDestilleringComboBox();
        updatePåfyldningListView();
    }

    private void updatePåfyldningListView() {
        lvwRegisteredePåfyldninger.getItems().setAll(Controller.getPåfyldninger());
    }

    private void updateDestilleringComboBox() {
        cbDestillering.getItems().setAll(Controller.getDestilleringer());
    }

    private void updateFadComboBox() {
        cbFad.getItems().setAll(Controller.getFade());
    }

    public void registrérPåfyldningAction() {
        if (erTom(cbDestillering) || erTom(cbFad) || erTom(txfAntalLiter)
                || erTom(dpPåfyldningsdato) || erTom(txfAlkoProcent)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }

        Double antalLiter = læsDecimaltal(txfAntalLiter, "Antal liter");
        if (antalLiter == null) {
            return;
        }
        Double alkoProcent = læsDecimaltal(txfAlkoProcent, "Alkoholprocent");
        if (alkoProcent == null) {
            return;
        }

        Destillering destillering = cbDestillering.getValue();
        Fad fad = cbFad.getValue();
        LocalDate påfyldningsdato = dpPåfyldningsdato.getValue();

        try {
            Controller.registrerPåfyldning(påfyldningsdato, antalLiter, alkoProcent, fad, destillering);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Påfyldning kunne ikke registreres", e.getMessage());
            return;
        }
        updatePåfyldningListView();

        ryd(txfAlkoProcent);
        ryd(txfAntalLiter);
        ryd(cbFad);
        ryd(cbDestillering);
        ryd(dpPåfyldningsdato);
    }
}
