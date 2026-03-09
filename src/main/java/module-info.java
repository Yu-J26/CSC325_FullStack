module edu.farmingdale.csc325_fullstack {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.farmingdale.csc325_fullstack to javafx.fxml;
    exports edu.farmingdale.csc325_fullstack;
}