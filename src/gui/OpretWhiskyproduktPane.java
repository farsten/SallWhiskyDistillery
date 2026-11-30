package gui;

import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Blanding;
import model.Fad;
import storage.Storage;

import java.time.LocalDate;

public class OpretWhiskyproduktPane extends GridPane {
    TextField txfProduktID;
    TextField txfFlaskeNr;
    DatePicker dpTappeDato;
    ComboBox<Blanding> cbBlanding;
    TextField txfLiter; //flaskens kapacitet
    TextField txfAntalFlaskerProduceres;


    public OpretWhiskyproduktPane() {
        initContent();
    }

    private void initContent() {
        setPadding(new Insets(20));
        setHgap(10);
        setVgap(10);

        //Overskrift
        Label lblOpretWhisky = new Label("Opret whiskyprodukt");
        add(lblOpretWhisky, 0, 0, 2, 1);
        // Overskriftens farve, tykkelse og størrelse
        lblOpretWhisky.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        //Label for produkt-ID, flaskeNr, dato, blanding, liter
        Label lblProduktID = new Label("Whisky-ID");
        Label lblDato = new Label("Dato for tapning");
        Label lblBlanding = new Label("Vælg blanding");
        Label lblFlaskeKapacitet = new Label("Ml for flaske");
        Label lblAntalFlaskerProduceres = new Label("Antal flasker der skal produceres");

        add(lblProduktID, 0, 2);
        add(lblDato, 2, 2);
        add(lblBlanding, 0, 4);
        add(lblFlaskeKapacitet, 2, 4);
        add(lblAntalFlaskerProduceres, 0, 7);

        /*Textfields og comboboxes produkt-ID, blanding,
        flaskekapacitet og Datepicker for tappedato */
        txfProduktID = new TextField();
        cbBlanding = new ComboBox<>();
        txfLiter = new TextField();
        dpTappeDato = new DatePicker();
        txfAntalFlaskerProduceres = new TextField();
        add(txfProduktID, 0, 3);
        add(dpTappeDato, 2, 3);
        add(cbBlanding, 0, 5);
        add(txfLiter, 2, 5);
        add(txfAntalFlaskerProduceres, 0, 8);


        //Button til oprettelse
        Button btnProducer = new Button("Producér");
        add(btnProducer, 6, 15);
        btnProducer.setOnAction(event -> producerWhiskyAction());

    }

    private void updateBlandingComboBox() {
        cbBlanding.getItems().setAll(Storage.getBlandinger());

    }

    public void producerWhiskyAction() {
        String whiskyIDTekst = txfProduktID.getText().trim();
        LocalDate datoForTapning = dpTappeDato.getValue();
        Blanding blanding = cbBlanding.getValue();
        String flaskeKapacitetTekst = txfLiter.getText().trim();
        String antalFlaskerTekst = txfAntalFlaskerProduceres.getText().trim();
        int id;
        double flaskeKapacitet;
        int antalFlasker;

        if (whiskyIDTekst.isEmpty() || datoForTapning == null || blanding == null || flaskeKapacitetTekst.isEmpty() || antalFlaskerTekst.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Manglende information");
            alert.setHeaderText("Husk at udfylde alle felter");
            alert.setContentText("Udfyld felterne whisky-ID, dato, blanding, ml for flaske og antallet af flasker, der skal produceres");
            alert.showAndWait();
            return;
        }

        try {
            id = Integer.parseInt(whiskyIDTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText("'Whisky-ID' skal være et tal");

            alert.showAndWait();
            return;
        }
        try {
            flaskeKapacitet = Integer.parseInt(flaskeKapacitetTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText("'ml for flaske' skal være et tal");

            alert.showAndWait();
            return;
        }
        try {
            antalFlasker = Integer.parseInt(antalFlaskerTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText("'Antallet af flasker, der skal produceres' skal angives som tal");

            alert.showAndWait();
            return;
        }
        if (antalFlasker > (blanding.getTotalLiter() / flaskeKapacitet)) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Fejlmeddelelse");
            alert.setHeaderText("Ønskede antal flasker kan ikke produceres");
            alert.setContentText("Der er ikke nok af valgte blanding til at producere det ønskede antal flasker");
            alert.showAndWait();
            return;
        }

        Controller.tapWhisky(blanding, datoForTapning, antalFlasker, flaskeKapacitet);

    }
}

