package edu.farmingdale.csc325_fullstack;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import java.io.IOException;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;

public class HelloApplication extends Application {

    private TextField lastNameField = new TextField();
    private TextField deptField = new TextField();
    private TextField majorField = new TextField();
    private TextField emailField = new TextField();
    private TextField imageUrlField = new TextField();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("FSC CSC325 - Full Stack Project");

        MenuBar menuBar = createMenuBar();

        Label titleLabel = new Label("FSC CSC325 _ Full Stack Project");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-padding: 10 0 10 20;");

        GridPane inputPane = new GridPane();
        inputPane.setHgap(10);
        inputPane.setVgap(10);
        inputPane.setPadding(new Insets(10, 20, 10, 20));
        inputPane.setAlignment(Pos.CENTER);

        inputPane.add(new Label("Last Name:"), 0, 0);
        inputPane.add(lastNameField, 1, 0);
        inputPane.add(new Label("Department:"), 2, 0);
        inputPane.add(deptField, 3, 0);
        inputPane.add(new Label("Major:"), 4, 0);
        inputPane.add(majorField, 5, 0);
        inputPane.add(new Label("Email:"), 0, 1);
        inputPane.add(emailField, 1, 1);
        inputPane.add(new Label("imageURL:"), 2, 1);
        inputPane.add(imageUrlField, 3, 1, 3, 1);

        VBox topContainer = new VBox(titleLabel, menuBar, inputPane);

        BorderPane root = new BorderPane();
        root.setTop(topContainer);

        Scene scene = new Scene(root, 900, 550);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("File");
        fileMenu.getItems().addAll(
                new MenuItem("New"),
                new MenuItem("Open"),
                new MenuItem("Save"),
                new SeparatorMenuItem(),
                new MenuItem("Exit")
        );

        Menu editMenu = new Menu("Edit");
        editMenu.getItems().addAll(
                new MenuItem("Cut"),
                new MenuItem("Copy"),
                new MenuItem("Paste")
        );

        Menu themeMenu = new Menu("Theme");
        themeMenu.getItems().addAll(
                new MenuItem("Light"),
                new MenuItem("Dark")
        );

        Menu helpMenu = new Menu("Help");
        helpMenu.getItems().add(new MenuItem("About"));

        menuBar.getMenus().addAll(fileMenu, editMenu, themeMenu, helpMenu);
        return menuBar;
    }
}