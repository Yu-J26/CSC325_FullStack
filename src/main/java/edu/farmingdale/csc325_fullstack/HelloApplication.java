package edu.farmingdale.csc325_fullstack;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class HelloApplication extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("FSC CSC325 - Full Stack Project");

        StackPane root = new StackPane();
        Scene scene = new Scene(root, 900, 550);

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}