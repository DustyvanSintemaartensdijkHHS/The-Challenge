package nl.dreamteam;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/** Controller voor inlog.fxml: inloggen met e-mail en wachtwoord. */
public class InlogController {

    @FXML private TextField emailVeld;
    @FXML private PasswordField wachtwoordVeld;
    @FXML private Label foutLabel;   // voor meldingen, bijv. 'verkeerd wachtwoord'
    @FXML private Button inlogKnop;
    @FXML private Hyperlink wachtwoordVergetenLink;
    @FXML private Hyperlink accountMakenLink;

    @FXML
    private void initialize() {
        // Wordt automatisch aangeroepen nadat het scherm geladen is.
    }

    @FXML
    private void handleInloggen() {
        // TODO: gegevens controleren en naar het dashboard gaan
    }

    @FXML
    private void handleWachtwoordVergeten() {
        // TODO: wat moet er gebeuren als iemand zijn wachtwoord kwijt is?
    }

    @FXML
    private void handleNaarAccountMaken() {
        // TODO: naar het scherm account.fxml gaan
    }
}
