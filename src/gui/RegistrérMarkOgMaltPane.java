package gui;

import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.MaltBatch;
import model.Mark;
import storage.Storage;

import java.time.LocalDate;

public class RegistrérMarkOgMaltPane extends GridPane {
    DatePicker dpHøstDato;
    TextField txfKornsort;
    ComboBox<Mark> cbMarker;
    ListView<MaltBatch> lvwBatches = new ListView();
    TextField txfMarkNavn;
    ListView<Mark> lvwMarker = new ListView();

    public RegistrérMarkOgMaltPane() {
        initContent();
    }

    private void initContent() {
        setPadding(new Insets(20));
        setHgap(10);
        setVgap(10);

        Label lblRegistrérMark = new Label("Registrér mark");
        add(lblRegistrérMark, 0, 0);

        // Overskriftens farve, tykkelse og størrelse
        lblRegistrérMark.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        //labels for mark-ID og mark-navn
        Label lblMarkNavn = new Label("Markens navn   (*)");
        add(lblMarkNavn, 0, 1);

        //Textfields for mark-ID og mark-navn

        txfMarkNavn = new TextField();

        add(txfMarkNavn, 0, 2);

        //Registrér button
        Button btnRegistrérMark = new Button("Registrér");
        add(btnRegistrérMark, 2, 2);
        btnRegistrérMark.setOnAction(event -> registrérMarkAction());

        Label lblMarker = new Label("Registrerede marker");
        lblMarker.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");
        add(lblMarker, 6, 0);
        add(lvwMarker, 6, 1, 4, 3);
        lvwMarker.setPrefSize(300, 200);

        updateMarkListView();

        //Overskrift for malt
        Label lblRegistrérMaltBatch = new Label("Registrér maltbatch");
        add(lblRegistrérMaltBatch, 0, 4, 2, 1);
        lblRegistrérMaltBatch.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        //Labels for høstdato, kornsort og "vælg mark"
        Label lblHøstDato = new Label("Høstdato   (*)");
        add(lblHøstDato, 0, 5);
        Label lblKortsort = new Label("Kornsort   (*)");
        add(lblKortsort, 2, 5);
        Label lblVælgMark = new Label("Vælg mark   (*)");
        add(lblVælgMark, 0, 7);

        //Høstdato datepicker, Textfield for kornsort og VælgMark combobox
        dpHøstDato = new DatePicker();
        add(dpHøstDato, 0, 6);

        txfKornsort = new TextField();
        add(txfKornsort, 2, 6);

        cbMarker = new ComboBox<>();
        add(cbMarker, 0, 8);

        //RegistrérMalt button
        Button btnRegistrérMalt = new Button("Registrér");
        add(btnRegistrérMalt, 3, 8);

        Label lblRegistreredeBatches = new Label("Registrerede maltbatches");
        lblRegistreredeBatches.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");
        add(lblRegistreredeBatches, 6, 4);
        add(lvwBatches, 6, 5, 4, 6);
        lvwBatches.setPrefSize(300, 200);

        btnRegistrérMalt.setOnAction(event -> registrérBatchAction());
        updateRegistreredeBatches();
        updateVælgMarkComboBox();
        //____________________________________________________________


    }

    private void updateMarkListView() {
        lvwMarker.getItems().setAll(Controller.getMarker());
    }

    public void registrérMarkAction() {
        String markNavn = txfMarkNavn.getText().trim();


        if (markNavn.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Manglende information");
            alert.setHeaderText("Husk at udfylde alle felter");
            alert.setContentText("Udfyld markens navn");

            alert.showAndWait();
            return;
        }
        try {
            Controller.opretMark(markNavn);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Mark kunne ikke registreres", e.getMessage());
            return;
        }
        updateMarkListView();
        updateVælgMarkComboBox();
        txfMarkNavn.clear();
    }

    private void updateRegistreredeBatches() {
        lvwBatches.getItems().setAll(Controller.getMaltBatch());
    }

    public void updateVælgMarkComboBox() {
        cbMarker.getItems().setAll(Controller.getMarker());
    }

    public void registrérBatchAction() {
        LocalDate høstDato = dpHøstDato.getValue();
        Mark mark = cbMarker.getValue();
        String kornsort = txfKornsort.getText().trim();
        if (høstDato == null || mark == null || kornsort.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Manglende information");
            alert.setHeaderText("Husk at udfylde alle felter");
            alert.setContentText("Udfyld batch-ID, høstdato, kornsort og vælg mark");

            alert.showAndWait();
            return;
        }
        try {
            Controller.opretMaltBatch(kornsort, høstDato, mark);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Maltbatch kunne ikke registreres", e.getMessage());
            return;
        }
        updateRegistreredeBatches();

        dpHøstDato.setValue(null);
        cbMarker.setValue(null);
        txfKornsort.clear();

    }

}
