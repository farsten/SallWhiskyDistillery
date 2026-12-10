package gui;

import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import model.Blanding;
import model.Fad;
import model.Whisky;
import storage.Storage;

import java.time.LocalDate;

public class OpretWhiskyproduktPane extends GridPane {
    DatePicker dpTappeDato;
    ComboBox<Blanding> cbBlanding;
    TextField txfLiter; //flaskens kapacitet
    TextField txfAntalFlaskerProduceres;
    TableView<Whisky> tbvwIDNavn;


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
        Label lblDato = new Label("Dato for tapning");
        Label lblBlanding = new Label("Vælg blanding");
        Label lblFlaskeKapacitet = new Label("Ml for flaske");
        Label lblAntalFlaskerProduceres = new Label("Antal flasker der skal produceres");


        add(lblDato, 2, 2);
        add(lblBlanding, 0, 2);
        add(lblFlaskeKapacitet, 0, 5);
        add(lblAntalFlaskerProduceres, 2, 5);

        /*Textfields og comboboxes produkt-ID, blanding,
        flaskekapacitet og Datepicker for tappedato */
        cbBlanding = new ComboBox<>();
        txfLiter = new TextField();
        dpTappeDato = new DatePicker();
        txfAntalFlaskerProduceres = new TextField();
        add(dpTappeDato, 2, 3);
        add(cbBlanding, 0, 3, 2, 1);
        cbBlanding.setPrefWidth(200);
        add(txfLiter, 0, 6);
        add(txfAntalFlaskerProduceres, 2, 6);


        //Button til oprettelse
        Button btnProducer = new Button("Producér");
        add(btnProducer, 6, 15);
        btnProducer.setOnAction(event -> producerWhiskyAction());

        //overskrift
        Label lblRegistreredeWhiskyProdukter = new Label("Registrerede whiskyprodukter");
        add(lblRegistreredeWhiskyProdukter, 7, 0, 2, 1);
        // Overskriftens farve, tykkelse og størrelse
        lblRegistreredeWhiskyProdukter.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        //TableView for produkt-id og navn
        tbvwIDNavn = new TableView<>();
        TableColumn<Whisky, Integer> colBlanding = new TableColumn<>("Blanding");
        TableColumn<Whisky, Integer> colWhiskyID = new TableColumn<>("Whisky-ID");
        TableColumn<Whisky, String> colTappeDato = new TableColumn<>("Tappedato");
        TableColumn<Whisky, Integer> colFlaskeNr = new TableColumn<>("Flaske-nr");

        colBlanding.setCellValueFactory(new PropertyValueFactory<>("Blanding"));
        colWhiskyID.setCellValueFactory(new PropertyValueFactory<>("WhiskyId"));
        colTappeDato.setCellValueFactory(new PropertyValueFactory<>("tappeDato"));
        colFlaskeNr.setCellValueFactory(new PropertyValueFactory<>("flaskeNr"));

        tbvwIDNavn.getColumns().add(colBlanding);
        tbvwIDNavn.getColumns().add(colWhiskyID);
        tbvwIDNavn.getColumns().add(colTappeDato);
        tbvwIDNavn.getColumns().add(colFlaskeNr);
        add(tbvwIDNavn, 7, 2, 8, 10);
        updateWhiskyTableView();
        updateBlandingComboBox();

        Label lblSamletAntalLiterIBlanding = new Label("Liter tilbage: -");
        add(lblSamletAntalLiterIBlanding,0,4);

        cbBlanding.valueProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null) {
                double liter = Controller.beregnLiterTilbageBlanding(newValue);
                lblSamletAntalLiterIBlanding.setText("Liter tilbage: " + liter + " L");
            } else {
                lblSamletAntalLiterIBlanding.setText("Liter tilbage: -");
            }
        });

    }

    private void updateWhiskyTableView() {
        tbvwIDNavn.getItems().setAll(Controller.getWhiskyer());

    }

    public void updateBlandingComboBox() {
        cbBlanding.getItems().clear();
        for (Blanding blanding : Controller.getBlandinger()) {
            if (Controller.beregnLiterTilbageBlanding(blanding) > 0.000001) {
                cbBlanding.getItems().add(blanding);
            }
        }

    }

    public void producerWhiskyAction() {
        LocalDate datoForTapning = dpTappeDato.getValue();
        Blanding blanding = cbBlanding.getValue();
        String flaskeKapacitetTekst = txfLiter.getText().trim();
        String antalFlaskerTekst = txfAntalFlaskerProduceres.getText().trim();

        double flaskeKapacitet;
        int antalFlasker;

        if (datoForTapning == null || blanding == null || flaskeKapacitetTekst.isEmpty() || antalFlaskerTekst.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Manglende information");
            alert.setHeaderText("Husk at udfylde alle felter med (*)");
            alert.showAndWait();
            return;
        }

        try {
            flaskeKapacitet = Integer.parseInt(flaskeKapacitetTekst) / 1000.0;
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("'Ml for flaske' skal være et heltal");
            alert.showAndWait();
            return;
        }

        try {
            antalFlasker = Integer.parseInt(antalFlaskerTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("'Antal flasker' skal være et heltal");
            alert.showAndWait();
            return;
        }

        try {
            Controller.opretWhisky(blanding, datoForTapning, antalFlasker, flaskeKapacitet);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Whiskyprodukt kunne ikke oprettes", e.getMessage());
            return;
        }

        updateWhiskyTableView();
        updateBlandingComboBox();
        dpTappeDato.setValue(null);
        cbBlanding.setValue(null);
        txfLiter.clear();
        txfAntalFlaskerProduceres.clear();
    }
}

