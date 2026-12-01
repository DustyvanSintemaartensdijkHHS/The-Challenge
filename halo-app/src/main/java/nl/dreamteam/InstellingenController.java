package nl.dreamteam;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/** Controller voor instellingen.fxml: gegevens van de gebruiker aanpassen. */
public class InstellingenController {

    @FXML private TextField emailVeld;
    @FXML private PasswordField wachtwoordVeld;
    @FXML private TextField naamVeld;
    @FXML private TextField gebruikersnaamVeld;
    @FXML private Label meldingLabel;   // bijv. 'opgeslagen!'
    @FXML private Button annuleerKnop;
    @FXML private Button opslaanKnop;

    @FXML
    private void initialize() {
        // Wordt automatisch aangeroepen nadat het scherm geladen is.
    }

    @FXML
    private void handleAnnuleren() {
        // TODO: terug naar het dashboard zonder op te slaan
    }

    @FXML
    private void handleOpslaan() {
        // TODO: nieuwe gegevens controleren en opslaan
    }
}
