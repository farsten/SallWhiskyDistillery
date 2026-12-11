package gui;

import controller.Controller;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Blanding;
import model.Whisky;

import java.time.LocalDate;

public class OpretWhiskyproduktPane extends FormularLeaf {
    DatePicker dpTappeDato;
    ComboBox<Blanding> cbBlanding;
    TextField txfLiter; //flaskens kapacitet
    TextField txfAntalFlaskerProduceres;
    TableView<Whisky> tbvwIDNavn;


    public OpretWhiskyproduktPane() {
        initContent();
    }

    private void initContent() {
        //Overskrift
        Label lblOpretWhisky = opretOverskrift("Opret whiskyprodukt");
        add(lblOpretWhisky, 0, 0, 2, 1);

        //Label for dato, blanding, flaskens størrelse og antal flasker
        Label lblDato = new Label("Dato for tapning   (*)");
        Label lblBlanding = new Label("Vælg blanding   (*)");
        Label lblFlaskeKapacitet = new Label("Ml for flaske   (*)");
        Label lblAntalFlaskerProduceres = new Label("Antal flasker der skal produceres   (*)");


        add(lblDato, 2, 2);
        add(lblBlanding, 0, 2);
        add(lblFlaskeKapacitet, 0, 5);
        add(lblAntalFlaskerProduceres, 2, 5);

        /*Textfields og comboboxes for blanding,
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
        Label lblRegistreredeWhiskyProdukter = opretOverskrift("Registrerede whiskyprodukter");
        add(lblRegistreredeWhiskyProdukter, 7, 0, 2, 1);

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

        Label lblSamletAntalLiterIBlanding = new Label("Liter tilbage: -");
        add(lblSamletAntalLiterIBlanding, 0, 4);

        cbBlanding.valueProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null) {
                double liter = Controller.beregnLiterTilbageBlanding(newValue);
                lblSamletAntalLiterIBlanding.setText("Liter tilbage: " + liter + " L");
            } else {
                lblSamletAntalLiterIBlanding.setText("Liter tilbage: -");
            }
        });

        opdater();
    }

    @Override
    public void opdater() {
        updateWhiskyTableView();
        updateBlandingComboBox();
    }

    private void updateWhiskyTableView() {
        tbvwIDNavn.getItems().setAll(Controller.getWhiskyer());

    }

    private void updateBlandingComboBox() {
        cbBlanding.getItems().clear();
        for (Blanding blanding : Controller.getBlandinger()) {
            if (Controller.beregnLiterTilbageBlanding(blanding) > 0.000001) {
                cbBlanding.getItems().add(blanding);
            }
        }

    }

    public void producerWhiskyAction() {
        if (erTom(dpTappeDato) || erTom(cbBlanding) || erTom(txfLiter) || erTom(txfAntalFlaskerProduceres)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }

        //ml omregnes til liter
        Integer ml = læsHeltal(txfLiter, "Ml for flaske");
        if (ml == null) {
            return;
        }
        double flaskeKapacitet = ml / 1000.0;

        Integer antalFlasker = læsHeltal(txfAntalFlaskerProduceres, "Antal flasker");
        if (antalFlasker == null) {
            return;
        }

        LocalDate datoForTapning = dpTappeDato.getValue();
        Blanding blanding = cbBlanding.getValue();

        try {
            Controller.opretWhisky(blanding, datoForTapning, antalFlasker, flaskeKapacitet);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Whiskyprodukt kunne ikke oprettes", e.getMessage());
            return;
        }

        updateWhiskyTableView();
        updateBlandingComboBox();
        ryd(dpTappeDato);
        ryd(cbBlanding);
        ryd(txfLiter);
        ryd(txfAntalFlaskerProduceres);
    }
}
