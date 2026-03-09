package edu.farmingdale.csc325_fullstack;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private TableView<Student> tableView = new TableView<>();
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

        setupTableView();
        tableView.setItems(getSampleStudents());

        HBox bottomButtons = new HBox(10);
        bottomButtons.setPadding(new Insets(10, 20, 10, 20));
        bottomButtons.setAlignment(Pos.CENTER_RIGHT);

        Button clearBtn = new Button("Clear");
        Button addBtn = new Button("Add");
        Button deleteBtn = new Button("Delete");
        Button editBtn = new Button("Edit");

        clearBtn.setOnAction(e -> clearFields());
        addBtn.setOnAction(e -> System.out.println("Add clicked"));
        deleteBtn.setOnAction(e -> deleteStudent());
        editBtn.setOnAction(e -> System.out.println("Edit clicked"));

        bottomButtons.getChildren().addAll(clearBtn, addBtn, deleteBtn, editBtn);

        Label statusLabel = new Label("No content in table");
        statusLabel.setPadding(new Insets(5, 20, 5, 20));
        statusLabel.setStyle("-fx-font-style: italic; -fx-text-fill: #7f8c8d;");

        VBox topContainer = new VBox(titleLabel, menuBar, inputPane);
        VBox centerContainer = new VBox(tableView, bottomButtons, statusLabel);
        VBox.setVgrow(tableView, Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.setTop(topContainer);
        root.setCenter(centerContainer);

        Scene scene = new Scene(root, 900, 550);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void setupTableView() {
        TableColumn<Student, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Student, String> firstNameCol = new TableColumn<>("First Name");
        firstNameCol.setCellValueFactory(new PropertyValueFactory<>("firstName"));

        TableColumn<Student, String> lastNameCol = new TableColumn<>("Last Name");
        lastNameCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));

        TableColumn<Student, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(new PropertyValueFactory<>("department"));

        TableColumn<Student, String> majorCol = new TableColumn<>("Major");
        majorCol.setCellValueFactory(new PropertyValueFactory<>("major"));

        TableColumn<Student, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        tableView.getColumns().addAll(idCol, firstNameCol, lastNameCol, deptCol, majorCol, emailCol);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableView.setPrefHeight(300);
    }

    private ObservableList<Student> getSampleStudents() {
        return FXCollections.observableArrayList(
                new Student(1, "John", "Doe", "Computer Science", "Software Engineering", "john.doe@example.com"),
                new Student(2, "Jane", "Smith", "Mathematics", "Applied Math", "jane.smith@example.com"),
                new Student(3, "Bob", "Johnson", "Physics", "Astrophysics", "bob.j@example.com"),
                new Student(4, "Alice", "Brown", "Computer Science", "Cybersecurity", "alice.b@example.com")
        );
    }

    private void clearFields() {
        lastNameField.clear();
        deptField.clear();
        majorField.clear();
        emailField.clear();
        imageUrlField.clear();
    }

    private void deleteStudent() {
        Student selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            tableView.getItems().remove(selected);
        }
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("File");
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> System.exit(0));
        fileMenu.getItems().addAll(
                new MenuItem("New"),
                new MenuItem("Open"),
                new MenuItem("Save"),
                new SeparatorMenuItem(),
                exitItem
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
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> showAbout());
        helpMenu.getItems().add(aboutItem);

        menuBar.getMenus().addAll(fileMenu, editMenu, themeMenu, helpMenu);
        return menuBar;
    }

    private void showAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("FSC CSC325 Full Stack Project");
        alert.setContentText("Sample JavaFX application with menus and table.");
        alert.showAndWait();
    }

    public static class Student {
        private final int id;
        private final String firstName;
        private final String lastName;
        private final String department;
        private final String major;
        private final String email;

        public Student(int id, String firstName, String lastName, String department, String major, String email) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.department = department;
            this.major = major;
            this.email = email;
        }

        public int getId() { return id; }
        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }
        public String getDepartment() { return department; }
        public String getMajor() { return major; }
        public String getEmail() { return email; }
    }
}
