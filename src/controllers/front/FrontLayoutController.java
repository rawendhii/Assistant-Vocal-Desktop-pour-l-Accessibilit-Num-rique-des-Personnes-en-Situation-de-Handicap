package controllers.front;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

public class FrontLayoutController {

    @FXML
    private StackPane contentArea;

    @FXML
    public void initialize() {
        loadPage("/views/front/home.fxml");
    }

    private void loadPage(String path) {
        try {
            Parent page = FXMLLoader.load(getClass().getResource(path));
            contentArea.getChildren().setAll(page);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void goHome() {
        loadPage("/views/front/home.fxml");
    }
    @FXML
    public void goVoice() {
        loadPage("/views/front/voice.fxml");
    }

    @FXML
    public void goFiles() {
        loadPage("/views/front/files.fxml");
    }

    @FXML
    public void goHelp() {
        loadPage("/views/front/help.fxml");
    }

}
