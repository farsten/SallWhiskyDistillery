package gui;

import controller.Controller;
import javafx.scene.control.*;
import model.Destillering;
import model.MaltBatch;
import model.Medarbejder;

import java.time.LocalDate;

public class RegistrérDestilleringsPane extends FormularLeaf {
    ComboBox<MaltBatch> cbBatch;
    ComboBox<Medarbejder> cbAnsvarlig;
    DatePicker dpStartDato;
    DatePicker dpSlutDato;
    TextField txfAlkoProcent;
    TextField txfMængde;
    ListView<Destillering> lvwDestilleringer;
    TextField txfRøgelse;
    TextArea txaKommentar;

    public RegistrérDestilleringsPane() {
        initContent();
    }

    private void initContent() {
        //overskrift
        Label lblRegistrérDestillering = opretOverskrift("Registrér destillering");
        add(lblRegistrérDestillering, 0, 0);

        //Labels for maltbatch, destilleringsansvarlig, startdato, slutdato, alkoholprocent og mængde samt røgelse og kommentar
        Label lblMaltBatch = new Label("Vælg maltbatch   (*)");
        add(lblMaltBatch, 0, 1);

        Label lblDestilleringsAnsvarlig = new Label("Destilleringsansvarlig   (*)");
        add(lblDestilleringsAnsvarlig, 2, 1);

        Label lblStartDato = new Label("Startdato   (*)");
        add(lblStartDato, 0, 3);

        Label lblSlutdato = new Label("Slutdato   (*)");
        add(lblSlutdato, 2, 3);

        Label lblAlkoProcent = new Label("Alkoholprocent (%)   (*)");
        add(lblAlkoProcent, 0, 5);

        Label lblMængde = new Label("Mængde (liter)   (*)");
        add(lblMængde, 2, 5);

        Label lblRøgelse = new Label("Rygemateriale");
        add(lblRøgelse, 0, 7);

        Label lblKommentar = new Label("Evt. kommentar");
        add(lblKommentar, 2, 7);

        /*Tekstfelter, ComboBoxes, DatePickers for
          maltbatch, destilleringsansvarlig, startdato, slutdato, alkoholprocent og mængde samt røgelse og kommentar*/
        cbBatch = new ComboBox<>();
        add(cbBatch, 0, 2);
        cbBatch.setPrefWidth(200);

        cbAnsvarlig = new ComboBox<>();
        add(cbAnsvarlig, 2, 2);
        cbAnsvarlig.setPrefWidth(200);
        dpStartDato = new DatePicker();
        add(dpStartDato, 0, 4);

        dpSlutDato = new DatePicker();
        add(dpSlutDato, 2, 4);

        txfAlkoProcent = new TextField();
        add(txfAlkoProcent, 0, 6);

        txfMængde = new TextField();
        add(txfMængde, 2, 6);

        txfRøgelse = new TextField();
        add(txfRøgelse, 0, 8);

        txaKommentar = new TextArea();
        add(txaKommentar, 2, 8, 1, 2);
        txaKommentar.setPrefSize(200, 200);
        //Registrér button
        Button btnRegistrérDestillering = new Button("Registrér");

        add(btnRegistrérDestillering, 3, 11, 2, 1);
        btnRegistrérDestillering.setPrefWidth(100);
        btnRegistrérDestillering.setOnAction(event -> registrérDestilleringAction());

        //Label og ListView over destilleringer
        Label lblRegistreredeDestilleringer = opretOverskrift("Registrerede destilleringer");
        add(lblRegistreredeDestilleringer, 6, 0);

        lvwDestilleringer = new ListView<>();
        add(lvwDestilleringer, 6, 1, 2, 8);
        lvwDestilleringer.setPrefHeight(200);
        opdater();
    }

    @Override
    public void opdater() {
        updateRegistreredeDestilleringer();
        updateMaltBatchComboBox();
        updateDestilleringsAnsvarlig();
    }

    private void updateRegistreredeDestilleringer() {
        lvwDestilleringer.getItems().setAll(Controller.getDestilleringer());
    }

    private void updateMaltBatchComboBox() {
        cbBatch.getItems().setAll(Controller.getMaltBatch());
    }

    private void updateDestilleringsAnsvarlig() {
        cbAnsvarlig.getItems().setAll(Controller.getMedarbejdere());
    }

    public void registrérDestilleringAction() {
        if (erTom(cbBatch) || erTom(cbAnsvarlig) || erTom(dpStartDato)
                || erTom(dpSlutDato) || erTom(txfAlkoProcent) || erTom(txfMængde)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }

        Double alkoholprocent = læsDecimaltal(txfAlkoProcent, "Alkoholprocent");
        if (alkoholprocent == null) {
            return;
        }
        Double mængde = læsDecimaltal(txfMængde, "Mængde");
        if (mængde == null) {
            return;
        }

        MaltBatch batch = cbBatch.getValue();
        Medarbejder ansvarlig = cbAnsvarlig.getValue();
        LocalDate startDato = dpStartDato.getValue();
        LocalDate slutDato = dpSlutDato.getValue();
        String rygemateriale = txfRøgelse.getText().trim();
        String kommentar = txaKommentar.getText().trim();

        try {
            Controller.registrerDestillering(startDato, slutDato, mængde, alkoholprocent, rygemateriale, kommentar, batch, ansvarlig);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Destillering kunne ikke registreres", e.getMessage());
            return;
        }
        updateRegistreredeDestilleringer();

        ryd(dpStartDato);
        ryd(dpSlutDato);
        ryd(txfMængde);
        ryd(txfAlkoProcent);
        ryd(txfRøgelse);
        ryd(txaKommentar);
        ryd(cbBatch);
        ryd(cbAnsvarlig);
    }


}
