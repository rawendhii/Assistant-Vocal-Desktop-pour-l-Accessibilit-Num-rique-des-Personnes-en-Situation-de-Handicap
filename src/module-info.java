module VoiceAssistant {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    exports application;

    opens application to javafx.fxml, javafx.graphics;
    opens controllers.front to javafx.fxml;
    opens controllers.back to javafx.fxml;
    opens models to javafx.base;


}
