package gui;

import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class FadeLagerPane extends TabPane {
    private RegistrérPåfyldningPane påfyldningPane;
    private AdministrerLagerPane administrerLagerPane;
    private RegistrérFadplaceringPane fadplaceringPane;
    private SøgFadePane søgFadePane;

    public FadeLagerPane() {
        initContent();
    }

    private void initContent() {
        //Underfaner
        Tab fadTab = new Tab("Registrér fad");
        Tab påfyldningTab = new Tab("Registrér påfyldning");
        Tab lagerTab = new Tab("Administrer lager");
        Tab fadplaceringTab = new Tab("Registrér fadplacering");
        Tab søgFadeTab = new Tab("Søg fade");

        getTabs().addAll(fadTab, påfyldningTab, lagerTab, fadplaceringTab, søgFadeTab);
        setTabClosingPolicy(TabClosingPolicy.UNAVAILABLE);

        getSelectionModel().select(fadTab);

        //Indhold i underfanerne
        fadTab.setContent(new RegistrérFadPane());

        påfyldningPane = new RegistrérPåfyldningPane();
        påfyldningTab.setContent(påfyldningPane);
        påfyldningTab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
            if (isSelected) {
                påfyldningPane.updateAlleComboBoxes();
            }
        });

        administrerLagerPane = new AdministrerLagerPane();
        lagerTab.setContent(administrerLagerPane);

        fadplaceringPane = new RegistrérFadplaceringPane();
        fadplaceringTab.setContent(fadplaceringPane);
        fadplaceringTab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
            if (isSelected) {
                fadplaceringPane.updateAlleComboBoxes();
            }
        });

        søgFadePane = new SøgFadePane();
        søgFadeTab.setContent(søgFadePane);
        søgFadeTab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
            if (isSelected) {
                søgFadePane.updateLagerComboBox();
            }
        });


        //Styling
        farverPåTabs(fadTab);
        farverPåTabs(påfyldningTab);
        farverPåTabs(lagerTab);
        farverPåTabs(fadplaceringTab);
        farverPåTabs(søgFadeTab);
    }

    public void updatePåfyldningPane() {
        påfyldningPane.updateAlleComboBoxes();
    }

    public void updateFadplaceringPane() {
        fadplaceringPane.updateAlleComboBoxes();
    }

    private void farverPåTabs(Tab tab) {

        Label label = new Label(tab.getText());
        tab.setText(null);
        tab.setGraphic(label);

        if (tab.isSelected()) {
            label.setStyle("-fx-font-weight: bold;" + "-fx-text-fill: #B96F49;"
            );
        } else {
            label.setStyle("-fx-font-weight: normal;" + "-fx-text-fill: black;");
        }

        tab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
                    if (isSelected) {
                        label.setStyle("-fx-font-weight: bold;" + "-fx-text-fill: #B96F49;");
                    } else {
                        label.setStyle("-fx-font-weight: normal;" + "-fx-text-fill: black;");
                    }
                }
        );
    }
}

