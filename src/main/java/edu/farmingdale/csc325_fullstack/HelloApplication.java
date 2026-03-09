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
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.Objects;

public class HelloApplication extends Application {

    private final TableView<Student> tableView = new TableView<>();
    private final TextField firstNameField = new TextField();
    private final TextField lastNameField = new TextField();
    private final TextField deptField = new TextField();
    private final TextField majorField = new TextField();
    private final TextField emailField = new TextField();
    private final TextField imageUrlField = new TextField();
    private final Label statusLabel = new Label("No content in table");

    private Student currentlyEditing = null;
    private boolean isDarkTheme = false;

    private BorderPane root;
    private VBox leftSidebar;
    private VBox rightSidebar;
    private HBox topBar;
    private HBox bottomBar;
    private StackPane tableContainer;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("FSC CSC325 - Full Stack Project");

        createTopBar();
        createLeftSidebar();
        createTableView();
        createRightSidebar();
        createBottomBar();

        root = new BorderPane();
        root.setTop(topBar);
        root.setLeft(leftSidebar);
        root.setCenter(tableContainer);
        root.setRight(rightSidebar);
        root.setBottom(bottomBar);

        applyTheme();

        Scene scene = new Scene(root, 1000, 600);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("style.css")).toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void createTopBar() {
        topBar = new HBox();
        topBar.setPrefHeight(40);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(0, 10, 0, 10));
        topBar.getStyleClass().add("top-bar");

        Label fileLabel = new Label("File");
        Label editLabel = new Label("Edit");
        Label themeLabel = new Label("Theme");
        Label helpLabel = new Label("Help");

        fileLabel.getStyleClass().add("menu-item");
        editLabel.getStyleClass().add("menu-item");
        themeLabel.getStyleClass().add("menu-item");
        helpLabel.getStyleClass().add("menu-item");

        themeLabel.setOnMouseClicked(_ -> {
            isDarkTheme = !isDarkTheme;
            applyTheme();
        });

        HBox menuBox = new HBox(20, fileLabel, editLabel, themeLabel, helpLabel);
        menuBox.setAlignment(Pos.CENTER_LEFT);

        Label titleLabel = new Label("FSC CSC325 _ Full Stack Project");
        titleLabel.getStyleClass().add("title-label");
        HBox.setHgrow(titleLabel, Priority.ALWAYS);
        titleLabel.setAlignment(Pos.CENTER);

        topBar.getChildren().addAll(menuBox, titleLabel);
    }

    private void createLeftSidebar() {
        leftSidebar = new VBox();
        leftSidebar.setPrefWidth(100);
        leftSidebar.setAlignment(Pos.TOP_CENTER);
        leftSidebar.setPadding(new Insets(20, 0, 0, 0));
        leftSidebar.getStyleClass().add("left-sidebar");

        StackPane avatar = new StackPane();
        avatar.setPrefSize(80, 80);
        Circle circle = new Circle(40);
        circle.getStyleClass().add("avatar-circle");
        Text userIcon = new Text("👤");
        userIcon.setFont(Font.font(40));
        userIcon.getStyleClass().add("avatar-icon");
        avatar.getChildren().addAll(circle, userIcon);

        leftSidebar.getChildren().add(avatar);
    }

    @SuppressWarnings("unchecked")
    private void createTableView() {
        TableColumn<Student, String> idCol = new TableColumn<>("ID");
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
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tableView.setPrefHeight(400);

        tableView.getSelectionModel().selectedItemProperty().addListener((_, _, newSelection) -> {
            if (newSelection != null) {
                populateFields(newSelection);
                currentlyEditing = newSelection;
            }
        });

        tableContainer = new StackPane(tableView);
        tableContainer.setPadding(new Insets(10));
        tableContainer.getStyleClass().add("table-container");

        tableView.setItems(getSampleStudents());
        updateStatus();
    }

    private void createRightSidebar() {
        rightSidebar = new VBox(10);
        rightSidebar.setPrefWidth(250);
        rightSidebar.setPadding(new Insets(20, 15, 20, 15));
        rightSidebar.getStyleClass().add("right-sidebar");

        firstNameField.setPromptText("First Name");
        lastNameField.setPromptText("Last Name");
        deptField.setPromptText("Department");
        majorField.setPromptText("Major");
        emailField.setPromptText("Email");
        imageUrlField.setPromptText("ImageURL");

        firstNameField.getStyleClass().add("input-field");
        lastNameField.getStyleClass().add("input-field");
        deptField.getStyleClass().add("input-field");
        majorField.getStyleClass().add("input-field");
        emailField.getStyleClass().add("input-field");
        imageUrlField.getStyleClass().add("input-field");

        Button clearBtn = new Button("Clear");
        Button addBtn = new Button("Add");
        Button deleteBtn = new Button("Delete");
        Button editBtn = new Button("Edit");

        clearBtn.getStyleClass().add("action-button");
        addBtn.getStyleClass().add("action-button");
        deleteBtn.getStyleClass().add("action-button");
        editBtn.getStyleClass().add("action-button");

        clearBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setMaxWidth(Double.MAX_VALUE);
        deleteBtn.setMaxWidth(Double.MAX_VALUE);
        editBtn.setMaxWidth(Double.MAX_VALUE);

        clearBtn.setOnAction(_ -> clearFields());
        addBtn.setOnAction(_ -> addStudent());
        deleteBtn.setOnAction(_ -> deleteStudent());
        editBtn.setOnAction(_ -> updateStudent());

        rightSidebar.getChildren().addAll(
                firstNameField, lastNameField, deptField, majorField, emailField, imageUrlField,
                clearBtn, addBtn, deleteBtn, editBtn
        );
    }

    private void createBottomBar() {
        bottomBar = new HBox();
        bottomBar.setPrefHeight(30);
        bottomBar.setAlignment(Pos.CENTER_LEFT);
        bottomBar.setPadding(new Insets(0, 10, 0, 10));
        bottomBar.getStyleClass().add("bottom-bar");

        statusLabel.getStyleClass().add("status-label");
        bottomBar.getChildren().add(statusLabel);
    }

    private void applyTheme() {
        if (isDarkTheme) {
            root.getStyleClass().remove("light-theme");
            root.getStyleClass().add("dark-theme");
        } else {
            root.getStyleClass().remove("dark-theme");
            root.getStyleClass().add("light-theme");
        }
    }

    private ObservableList<Student> getSampleStudents() {
        return FXCollections.observableArrayList(
                new Student("1", "John", "Doe", "Computer Science", "Software Engineering", "john.doe@example.com", ""),
                new Student("2", "Jane", "Smith", "Mathematics", "Applied Math", "jane.smith@example.com", ""),
                new Student("3", "Bob", "Johnson", "Physics", "Astrophysics", "bob.j@example.com", ""),
                new Student("4", "Alice", "Brown", "Computer Science", "Cybersecurity", "alice.b@example.com", "")
        );
    }

    private void clearFields() {
        firstNameField.clear();
        lastNameField.clear();
        deptField.clear();
        majorField.clear();
        emailField.clear();
        imageUrlField.clear();
        currentlyEditing = null;
        tableView.getSelectionModel().clearSelection();
    }

    private void addStudent() {
        if (firstNameField.getText().trim().isEmpty() || lastNameField.getText().trim().isEmpty()) {
            showAlert("Please fill in at least First Name and Last Name");
            return;
        }

        Student newStudent = new Student(
                String.valueOf(System.currentTimeMillis()),
                firstNameField.getText().trim(),
                lastNameField.getText().trim(),
                deptField.getText().trim(),
                majorField.getText().trim(),
                emailField.getText().trim(),
                imageUrlField.getText().trim()
        );

        tableView.getItems().add(newStudent);
        clearFields();
        updateStatus();
    }

    private void updateStudent() {
        if (currentlyEditing == null) {
            showAlert("Please select a row to edit");
            return;
        }

        currentlyEditing.setFirstName(firstNameField.getText().trim());
        currentlyEditing.setLastName(lastNameField.getText().trim());
        currentlyEditing.setDepartment(deptField.getText().trim());
        currentlyEditing.setMajor(majorField.getText().trim());
        currentlyEditing.setEmail(emailField.getText().trim());
        currentlyEditing.setImageURL(imageUrlField.getText().trim());

        tableView.refresh();
        clearFields();
        updateStatus();
    }

    private void deleteStudent() {
        if (currentlyEditing == null) {
            showAlert("Please select a row to delete");
            return;
        }

        tableView.getItems().remove(currentlyEditing);
        clearFields();
        updateStatus();
    }

    private void populateFields(Student s) {
        firstNameField.setText(s.getFirstName());
        lastNameField.setText(s.getLastName());
        deptField.setText(s.getDepartment());
        majorField.setText(s.getMajor());
        emailField.setText(s.getEmail());
        imageUrlField.setText(s.getImageURL());
    }

    private void updateStatus() {
        int count = tableView.getItems().size();
        if (count == 0) {
            statusLabel.setText("No content in table");
        } else {
            statusLabel.setText(count + " student(s) in table");
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Input Required");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static class Student {
        private final String id;
        private String firstName;
        private String lastName;
        private String department;
        private String major;
        private String email;
        private String imageURL;

        public Student(String id, String firstName, String lastName, String department, String major, String email, String imageURL) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.department = department;
            this.major = major;
            this.email = email;
            this.imageURL = imageURL;
        }

        public String getId() { return id; }
        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }
        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }
        public String getDepartment() { return department; }
        public void setDepartment(String department) { this.department = department; }
        public String getMajor() { return major; }
        public void setMajor(String major) { this.major = major; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getImageURL() { return imageURL; }
        public void setImageURL(String imageURL) { this.imageURL = imageURL; }
    }
}