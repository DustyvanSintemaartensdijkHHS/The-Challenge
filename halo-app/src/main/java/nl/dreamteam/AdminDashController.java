package nl.dreamteam;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/** Controller voor admindash.fxml: dashboard voor beheerders. */
public class AdminDashController {

    @FXML private Label logo;
    @FXML private Button uitlogKnop;
    @FXML private Label vervuilingLabel;   // totaal weggegooid gewicht
    @FXML private Label gebruikersAantalLabel;
    @FXML private Label puntenTotaalLabel;
    @FXML private Label actiefLabel;
    @FXML private Button allesBekijkenKnop;
    @FXML private TableView<Object> activiteitTabel;   // Object vervang je later door je eigen modelklasse
    @FXML private TableColumn<Object, String> naamKolom;
    @FXML private TableColumn<Object, String> emailKolom;
    @FXML private TableColumn<Object, String> activiteitKolom;
    @FXML private ListView<String> gebruikersLijst;
    @FXML private Label adminNaamLabel;
    @FXML private Label rolLabel;
    @FXML private Label initialenLabel;

    @FXML
    private void initialize() {
        // Wordt automatisch aangeroepen nadat het scherm geladen is.
    }

    @FXML
    private void handleUitloggen() {
        // TODO: terug naar inlog.fxml
    }

    @FXML
    private void handleAllesBekijken() {
        // TODO: alle activiteit tonen
    }
}
