module edu.garden {
    requires javafx.controls;
    requires javafx.fxml;

    opens edu.garden to javafx.fxml;
    exports edu.garden;
}
