package gui;

import com.sun.javafx.scene.control.FakeFocusTextField;
import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Lager;
import storage.Storage;

public class OpretLagerPane extends GridPane {
    TextField txfLagerID;
    TextField txfAdresse;
    TextField txfReoler;
    TextField txfHylder;
    TextField txfPladser;
    ListView<Lager> lvwLagre;

    public OpretLagerPane() {
        initContent();
    }

    private void initContent() {
        setPadding(new Insets(20));
        setHgap(10);
        setVgap(10);

        //Overskrift
        Label lblOpretLager = new Label("Opret lager");
        add(lblOpretLager, 0, 0, 2, 1);
        lblOpretLager.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        //Labels for lagerID, Adresse, antal reoler, antal hylder pr. reol og antal pladser pr hylder
        Label lblLagerID = new Label("Lager-ID");
        Label lblAdresse = new Label("Adresse");
        Label lblReoler = new Label("Antal reoler på lageret");
        Label lblHylderPrReol = new Label("Antal hylder pr reol");
        Label lblPladserPrHylde = new Label("Antal pladser pr hylde");
        add(lblLagerID, 0, 1);
        add(lblAdresse, 2, 1);
        add(lblReoler, 0, 3);
        add(lblHylderPrReol, 2, 3);
        add(lblPladserPrHylde, 0, 5);

        //TextFields for ovenstående
        txfLagerID = new TextField();
        txfAdresse = new TextField();
        txfReoler = new TextField();
        txfHylder = new TextField();
        txfPladser = new TextField();
        add(txfLagerID, 0, 2);
        add(txfAdresse, 2, 2);
        add(txfReoler, 0, 4);
        add(txfHylder, 2, 4);
        add(txfPladser, 0, 6);

        //button for oprettelse af lager
        Button btnOpret = new Button("Opret");
        add(btnOpret, 3, 7);
        btnOpret.setOnAction(event -> opretAction());

        //Label og ListView over allerede oprettede lagre
        Label lblOprettedeLagre = new Label("Oprettede lagre");
        add(lblOprettedeLagre, 5, 1);
        lvwLagre = new ListView<>();
        add(lvwLagre, 5, 2, 4, 6);
        lvwLagre.setPrefSize(500, 300);
        updateListViewLagre();
    }

    private void updateListViewLagre() {
        lvwLagre.getItems().setAll(Storage.getLagre());
    }

    public void opretAction() {
        String lagerIDTekst = txfLagerID.getText().trim();
        String adresse = txfAdresse.getText().trim();
        String reolTekst = txfReoler.getText().trim();
        String hyldeTekst = txfHylder.getText().trim();
        String pladsTekst = txfPladser.getText().trim();
        int lagerID;
        int reol;
        int hylde;
        int plads;

        if (lagerIDTekst.isEmpty() || adresse.isEmpty() || reolTekst.isEmpty() || hyldeTekst.isEmpty() || pladsTekst.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Husk at udfylde alle felter");
            alert.setContentText("Udfyld felterne fad og antal liter");
            alert.showAndWait();
            return;
        }
        try {
            lagerID = Integer.parseInt(lagerIDTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("'Lager-ID' skal være et tal");
            alert.showAndWait();
            return;
        }
        try {
            reol = Integer.parseInt(reolTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("'Antal reoler på lageret' skal være et tal");
            alert.showAndWait();
            return;
        }
        try {
            hylde = Integer.parseInt(hyldeTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("'Antal hylder pr reol' skal være et tal");
            alert.showAndWait();
            return;
        }
        try {
            plads = Integer.parseInt(pladsTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("'Antal pladser pr hylde' skal være et tal");
            alert.showAndWait();
            return;
        }

        Lager lager = Controller.opretLager(lagerID, adresse);

        for (int i = 1; i <= reol; i++) {
            Controller.opretReol(lager, i, hylde, plads);
        }

        updateListViewLagre();
        txfLagerID.clear();
        txfAdresse.clear();
        txfReoler.clear();
        txfHylder.clear();
        txfPladser.clear();
    }
}
