package controllers.back;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

public class BackLayoutController {

    @FXML
    private StackPane contentArea;

    @FXML
    public void initialize() {
        loadPage("/views/back/dashboard.fxml");
    }

    private void loadPage(String path) {
        try {
            Parent page = FXMLLoader.load(getClass().getResource(path));
            contentArea.getChildren().setAll(page);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML public void goDashboard() { loadPage("/views/back/dashboard.fxml"); }
    @FXML public void goUsers() { loadPage("/views/back/users.fxml"); }
    @FXML public void goCommands() { loadPage("/views/back/commands.fxml"); }

    @FXML
    public void goFront() {
        // Option simple: recharger le Front template dans la même fenêtre
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/front/front_layout.fxml"));
            contentArea.getScene().setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
