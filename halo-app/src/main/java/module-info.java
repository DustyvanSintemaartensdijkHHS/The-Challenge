module nl.dreamteam {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens nl.dreamteam to javafx.fxml;
    exports nl.dreamteam;
}
