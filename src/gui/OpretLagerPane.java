package gui;

import com.sun.javafx.scene.control.FakeFocusTextField;
import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Lager;
import storage.Storage;

public class OpretLagerPane extends GridPane {

    TextField txfAdresse;
    TextField txfReoler;
    TextField txfHylder;
    TextField txfPladser;
    ComboBox<Lager> cbLagre;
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
        Label lblAdresse = new Label("Adresse   (*)");
        Label lblReoler = new Label("Antal reoler til lageret   (*)");
        Label lblHylderPrReol = new Label("Antal hylder pr. reol   (*)");
        Label lblPladserPrHylde = new Label("Antal pladser pr. hylde   (*)");
        Label lblTilføjReolTilLager = new Label("Tilføj reoler til et lager");
        Label lblVælgLager = new Label("Vælg lager");
        add(lblTilføjReolTilLager, 0, 4, 3, 1);
        lblTilføjReolTilLager.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");
        add(lblVælgLager,0,6);
        add(lblAdresse, 0, 1);
        add(lblReoler, 0, 8);
        add(lblHylderPrReol, 2, 8);
        add(lblPladserPrHylde, 0, 10);

        //TextFields for ovenstående
        txfAdresse = new TextField();
        txfReoler = new TextField();
        txfHylder = new TextField();
        txfPladser = new TextField();
        cbLagre = new ComboBox<>();
        add(txfAdresse, 0, 2, 3, 1);
        add(txfReoler, 0, 9);
        add(txfHylder, 2, 9);
        add(txfPladser, 0, 11);
        add(cbLagre, 0, 7,1,1);
        cbLagre.setPrefWidth(200);


        //button for oprettelse af lager og tilføjelse af reol
        Button btnOpret = new Button("Opret");
        add(btnOpret, 3, 2);
        btnOpret.setOnAction(event -> opretAction());

        Button btnTilføjReol = new Button("Tilføj reol");
        add(btnTilføjReol, 3, 9);
        btnTilføjReol.setOnAction(event -> tilføjReolAction());

        //Label og ListView over allerede oprettede lagre
        Label lblOprettedeLagre = new Label("Oprettede lagre");
        lblOprettedeLagre.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");
        add(lblOprettedeLagre, 5, 0);
        lvwLagre = new ListView<>();
        add(lvwLagre, 5, 1, 4, 11);
        lvwLagre.setPrefSize(500, 300);
        updateLagerComboBox();
        updateListViewLagre();
    }

    private void updateListViewLagre() {
        lvwLagre.getItems().setAll(Storage.getLagre());
    }

    private void updateLagerComboBox(){
        cbLagre.getItems().setAll(Storage.getLagre());
    }

    public void tilføjReolAction() {
        Lager lager = cbLagre.getValue();
        String reolTekst = txfReoler.getText().trim();
        String hyldeTekst = txfHylder.getText().trim();
        String pladsTekst = txfPladser.getText().trim();

        int reol;
        int hylde;
        int plads;
        if (lager == null || reolTekst.isEmpty() || hyldeTekst.isEmpty() || pladsTekst.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Husk at udfylde alle felter");
            alert.setContentText("Udfyld felterne der har (*)");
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
        if (reol <= 0 || hylde <= 0 || plads <= 0) {
            GuiAlert.visFejl("Ugyldig indtastning",
                    "Antal reoler, hylder og pladser skal være større end 0");
            return;
        }
        try {
            int næsteReolNr = lager.getHøjesteReolNr() + 1;

            for (int i = 0; i < reol; i++) {
                Controller.opretReol(lager, næsteReolNr + i, hylde, plads);
            }

        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Reoler kunne ikke oprettes", e.getMessage());
            return;
        }
        updateListViewLagre();
        updateLagerComboBox();
        txfPladser.clear();
        txfHylder.clear();
        txfReoler.clear();
        cbLagre.setValue(null);
    }

    public void opretAction() {
        String adresse = txfAdresse.getText().trim();
        if (adresse.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Husk at udfylde alle felter");
            alert.setContentText("Udfyld felterne der har (*)");
            alert.showAndWait();
            return;
        }
        try {
            Controller.opretLager(adresse);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Lager kunne ikke oprettes", e.getMessage());
            return;
        }
        updateListViewLagre();
        updateLagerComboBox();
        txfAdresse.clear();

    }
}

