package nl.dreamteam;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/** Controller voor account.fxml: een nieuw account aanmaken. */
public class AccountController {

    @FXML private TextField emailVeld;
    @FXML private PasswordField wachtwoordVeld;
    @FXML private Label foutLabel;   // voor meldingen
    @FXML private Button accountMakenKnop;
    @FXML private Hyperlink naarInlogLink;

    @FXML
    private void initialize() {
        // Wordt automatisch aangeroepen nadat het scherm geladen is.
    }

    @FXML
    private void handleAccountMaken() {
        // TODO: invoer controleren en een nieuwe gebruiker opslaan
    }

    @FXML
    private void handleNaarInloggen() {
        // TODO: terug naar inlog.fxml
    }
}
