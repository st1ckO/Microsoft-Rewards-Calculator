module com.github.st1cko {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.github.st1cko to javafx.fxml;
    exports com.github.st1cko;
}
