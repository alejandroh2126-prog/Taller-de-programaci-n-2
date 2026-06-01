package org.example;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.ui.StudentMainView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        new StudentMainView().launcView(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}