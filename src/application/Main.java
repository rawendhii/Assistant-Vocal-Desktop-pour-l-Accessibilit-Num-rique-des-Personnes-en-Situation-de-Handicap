package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            services.Schema.init(); 

            Parent root = FXMLLoader.load(getClass().getResource("/views/back/back_layout.fxml"));
            Scene scene = new Scene(root, 900, 600);

            primaryStage.setTitle("Assistant Vocal");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
