package gui;

import controller.Controller;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import model.Medarbejder;

public class OpretMedarbejderPane extends FormularLeaf {
    TextField txfNavn;
    ListView<Medarbejder> lvwMedarbejdere;

    public OpretMedarbejderPane() {
        initContent();
    }

    private void initContent() {
        //Overskrift
        Label lblOpretMedarbejder = opretOverskrift("Opret medarbejder");
        add(lblOpretMedarbejder, 0, 0);

        //Labels for oprettelse og registrerede navne
        Label lblNavn = new Label("Navn   (*)");
        Label lblMedarbejdere = opretOverskrift("Registrerede medarbejdere");
        add(lblNavn, 0, 1);
        add(lblMedarbejdere, 6, 0);

        txfNavn = new TextField();
        add(txfNavn, 0, 2);


        Button btnOpret = new Button("Opret");
        add(btnOpret, 2, 2);
        lvwMedarbejdere = new ListView<>();
        add(lvwMedarbejdere, 6, 1, 2, 5);
        lvwMedarbejdere.setPrefSize(200, 300);

        btnOpret.setOnAction(event -> opretAction());
        opdater();
    }

    @Override
    public void opdater() {
        updateListViewMedarbejdere();
    }

    private void updateListViewMedarbejdere() {
        lvwMedarbejdere.getItems().setAll(Controller.getMedarbejdere());
    }

    private void opretAction() {
        if (erTom(txfNavn)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }
        try {
            Controller.opretMedarbejder(txfNavn.getText().trim());
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Medarbejder kunne ikke oprettes", e.getMessage());
            return;
        }
        updateListViewMedarbejdere();
        ryd(txfNavn);
    }
}
