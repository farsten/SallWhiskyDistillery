package gui;

import controller.Controller;
import javafx.scene.control.*;
import model.MaltBatch;
import model.Mark;
import java.time.LocalDate;

public class RegistrérMarkOgMaltPane extends FormularLeaf {
    DatePicker dpHøstDato;
    TextField txfKornsort;
    ComboBox<Mark> cbMarker;
    ListView<MaltBatch> lvwBatches = new ListView<>();
    TextField txfMarkNavn;
    ListView<Mark> lvwMarker = new ListView<>();

    public RegistrérMarkOgMaltPane() {
        initContent();
    }

    private void initContent() {
        Label lblRegistrérMark = opretOverskrift("Registrér mark");
        add(lblRegistrérMark, 0, 0);

        //label for mark-navn
        Label lblMarkNavn = new Label("Markens navn   (*)");
        add(lblMarkNavn, 0, 1);

        //Textfield for mark-navn
        txfMarkNavn = new TextField();
        add(txfMarkNavn, 0, 2);

        //Registrér button
        Button btnRegistrérMark = new Button("Registrér");
        add(btnRegistrérMark, 2, 2);
        btnRegistrérMark.setOnAction(event -> registrérMarkAction());

        Label lblMarker = opretOverskrift("Registrerede marker");
        add(lblMarker, 6, 0);
        add(lvwMarker, 6, 1, 4, 3);
        lvwMarker.setPrefSize(300, 200);

        //Overskrift for malt
        Label lblRegistrérMaltBatch = opretOverskrift("Registrér maltbatch");
        add(lblRegistrérMaltBatch, 0, 4, 2, 1);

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

        Label lblRegistreredeBatches = opretOverskrift("Registrerede maltbatches");
        add(lblRegistreredeBatches, 6, 4);
        add(lvwBatches, 6, 5, 4, 6);
        lvwBatches.setPrefSize(300, 200);

        btnRegistrérMalt.setOnAction(event -> registrérBatchAction());
        opdater();
    }

    @Override
    public void opdater() {
        updateMarkListView();
        updateRegistreredeBatches();
        updateVælgMarkComboBox();
    }

    private void updateMarkListView() {
        lvwMarker.getItems().setAll(Controller.getMarker());
    }

    public void registrérMarkAction() {
        if (erTom(txfMarkNavn)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }
        String markNavn = txfMarkNavn.getText().trim();

        try {
            Controller.opretMark(markNavn);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Mark kunne ikke registreres", e.getMessage());
            return;
        }
        updateMarkListView();
        updateVælgMarkComboBox();
        ryd(txfMarkNavn);
    }

    private void updateRegistreredeBatches() {
        lvwBatches.getItems().setAll(Controller.getMaltBatch());
    }

    private void updateVælgMarkComboBox() {
        cbMarker.getItems().setAll(Controller.getMarker());
    }

    public void registrérBatchAction() {
        if (erTom(dpHøstDato) || erTom(cbMarker) || erTom(txfKornsort)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }
        LocalDate høstDato = dpHøstDato.getValue();
        Mark mark = cbMarker.getValue();
        String kornsort = txfKornsort.getText().trim();

        try {
            Controller.opretMaltBatch(kornsort, høstDato, mark);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Maltbatch kunne ikke registreres", e.getMessage());
            return;
        }
        updateRegistreredeBatches();

        ryd(dpHøstDato);
        ryd(cbMarker);
        ryd(txfKornsort);
    }

}
