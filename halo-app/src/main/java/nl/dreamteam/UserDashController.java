package nl.dreamteam;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/** Controller voor main.fxml: dashboard voor gebruikers. */
public class UserDashController {

    @FXML private Label welkomLabel;
    @FXML private Button verbindKnop;
    @FXML private Label profielFoto;
    @FXML private Label puntenLabel;
    @FXML private Label levelLabel;
    @FXML private Button allesBekijkenKnop;
    @FXML private TableView<Object> interactieTabel;   // Object vervang je later door je eigen modelklasse
    @FXML private TableColumn<Object, String> eventIdKolom;
    @FXML private TableColumn<Object, String> soortKolom;
    @FXML private TableColumn<Object, String> puntenKolom;
    @FXML private Label puntenDoelLabel;
    @FXML private ProgressBar puntenDoelBalk;
    @FXML private Label leaderboardDoelLabel;
    @FXML private ProgressBar leaderboardDoelBalk;
    @FXML private ProgressBar derdeDoelBalk;
    @FXML private ListView<String> leaderboardLijst;

    @FXML
    private void initialize() {
        // Wordt automatisch aangeroepen nadat het scherm geladen is.
    }

    @FXML
    private void handleVerbind() {
        // TODO: verbinden met een prullenbak via een code
    }

    @FXML
    private void handleProfiel() {
        // TODO: bijv. naar instellingen.fxml gaan
    }

    @FXML
    private void handleAllesBekijken() {
        // TODO: alle interacties tonen
    }
}
