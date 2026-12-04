package gui;

import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class WhiskyProduktionerPane extends TabPane {
    OpretBlandingPane opretBlandingPane;
    public WhiskyProduktionerPane(){
        initContent();
    }
    private void initContent(){
        //underfaner
        Tab opretBlandingTab = new Tab("Opret blanding");
        Tab opretWhiskyTab = new Tab("Opret whiskyprodukt");


        getTabs().addAll(opretBlandingTab, opretWhiskyTab);
        setTabClosingPolicy(TabClosingPolicy.UNAVAILABLE);

        getSelectionModel().select(opretBlandingTab);

        //Indhold i underfanerne
        opretBlandingPane = new OpretBlandingPane();
        opretBlandingTab.setContent(opretBlandingPane);
        opretBlandingTab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
            if (isSelected) {
                opretBlandingPane.updateFadComboBox();
            }
        });
        OpretWhiskyproduktPane opretWhiskyproduktPane = new OpretWhiskyproduktPane();
        opretWhiskyTab.setContent(opretWhiskyproduktPane);
        opretWhiskyTab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
            if (isSelected) {
                IO.println("Whiskyfanen er valgt");
                opretWhiskyproduktPane.updateBlandingComboBox();
            }
        });


        //Styling
        farverPåTabs(opretBlandingTab);
        farverPåTabs(opretWhiskyTab);


    }
    public void updateOpretBlandingPane() {
        opretBlandingPane.updateFadComboBox();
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
