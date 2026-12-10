package gui;

import javafx.scene.control.Alert;

public class GuiAlert {
    public static void visFejl(String overskrift, String besked) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(overskrift);
        alert.setContentText(besked);
        alert.showAndWait();
    }

    public static void visInfo(String overskrift, String besked) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(overskrift);
        alert.setContentText(besked);
        alert.showAndWait();
    }

    public static void visUdfyldAlleFelter() {
        visInfo("Husk at udfylde alle felter", "Udfyld felterne der har (*)");
    }
}
