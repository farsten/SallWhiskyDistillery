package gui;

import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import model.Medarbejder;
import storage.Storage;

public class OpretMedarbejderPane extends GridPane {
    TextField txfNavn;
    ListView<Medarbejder> lvwMedarbejdere;
    public OpretMedarbejderPane(){
        initContent();
    }
    private void initContent(){
        setPadding(new Insets(20));
        setHgap(10);
        setVgap(10);

        //Overskrift
        Label lblOpretMedarbejder = new Label("Opret medarbejder");
        add(lblOpretMedarbejder,0,0);
        // Overskriftens farve, tykkelse og størrelse
        lblOpretMedarbejder.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        //Labels for oprettelse og registrerede navne
        Label lblNavn = new Label("Navn   (*)");
        Label lblMedarbejdere = new Label("Registrerede medarbejdere");
        add(lblNavn,0,1);
        add(lblMedarbejdere,6,0);
        lblMedarbejdere.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        txfNavn = new TextField();
        add(txfNavn,0,2);


        Button btnOpret = new Button("Opret");
        add(btnOpret,2,2);
        lvwMedarbejdere = new ListView<>();
        add(lvwMedarbejdere,6,1,2,5);
        lvwMedarbejdere.setPrefSize(200,300);

        btnOpret.setOnAction(event -> opretAction());
        updateListViewMedarbejdere();
    }
    private void updateListViewMedarbejdere (){
        lvwMedarbejdere.getItems().setAll(Controller.getMedarbejdere());
    }
    private void opretAction(){
        try{
            Controller.opretMedarbejder(txfNavn.getText().trim());
        } catch (IllegalArgumentException e){
            GuiAlert.visFejl("Medarbejder kunne ikke oprettes", e.getMessage());
        }
        updateListViewMedarbejdere();
        txfNavn.clear();
    }
}
