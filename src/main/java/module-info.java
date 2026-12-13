module com.github.st1cko {
    requires com.fasterxml.jackson.databind;
    requires javafx.controls;
    requires java.sql;

    exports com.github.st1cko;
    
    opens com.github.st1cko to javafx.graphics;
    opens com.github.st1cko.repository to com.fasterxml.jackson.databind;
}
