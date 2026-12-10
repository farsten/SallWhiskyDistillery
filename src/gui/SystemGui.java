package gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SystemGui extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Sall Whisky");

        BorderPane pane = new BorderPane();
        pane.setStyle("-fx-background-color: #F8F1EB;");

        initContent(pane);

        Scene scene = new Scene(pane, 1000, 600);
        stage.setScene(scene);
        stage.show();
    }

    private void initContent(BorderPane pane) {

        // OVERSKRIFTSBJÆLKE
        Label lblTitle = new Label("Sall Whisky");
        Label lblSystem = new Label("Destilleriets IT-System");

        HBox topBox = new HBox();

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topBox.getChildren().addAll(lblTitle, spacer, lblSystem);

        topBox.setPadding(new Insets(10));

        topBox.setStyle("-fx-background-color: #B34D1E;");

        lblTitle.setStyle("-fx-text-fill: white;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        lblSystem.setStyle("-fx-text-fill: white;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        pane.setTop(topBox);


        // UNDERFANER
        FaneComposite produktion = new FaneComposite();
        produktion.tilføjFane("Registrér mark og maltbatch", new RegistrérMarkOgMaltPane());
        produktion.tilføjFane("Opret medarbejder", new OpretMedarbejderPane());
        produktion.tilføjFane("Registrér destillering", new RegistrérDestilleringsPane());

        FaneComposite fadeOgLager = new FaneComposite();
        fadeOgLager.tilføjFane("Registrér fad", new RegistrérFadPane());
        fadeOgLager.tilføjFane("Registrér påfyldning", new RegistrérPåfyldningPane());
        fadeOgLager.tilføjFane("Administrer lager", new AdministrerLagerPane());
        fadeOgLager.tilføjFane("Registrér fadplacering", new RegistrérFadplaceringPane());
        fadeOgLager.tilføjFane("Søg fade", new SøgFadePane());

        FaneComposite whiskyprodukter = new FaneComposite();
        whiskyprodukter.tilføjFane("Opret blanding", new OpretBlandingPane());
        whiskyprodukter.tilføjFane("Opret whiskyprodukt", new OpretWhiskyproduktPane());

        FaneComposite historik = new FaneComposite();
        historik.tilføjFane("Historik", new VisHistorikPane());


        // HOVEDFANER
        FaneComposite hovedfaner = new FaneComposite();
        hovedfaner.tilføjFane("Produktion", produktion);
        hovedfaner.tilføjFane("Fade og lager", fadeOgLager);
        hovedfaner.tilføjFane("Whiskyprodukter", whiskyprodukter);
        hovedfaner.tilføjFane("Historik", historik);


        // BAGGRUNDSFARVE
        hovedfaner.setStyle("-fx-background-color: #F8F1EB;");
        pane.setCenter(hovedfaner);
    }
}
