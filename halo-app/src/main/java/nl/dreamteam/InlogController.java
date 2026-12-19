package nl.dreamteam;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Controller voor inlog.fxml: inloggen met e-mail en wachtwoord. */
public class InlogController {

    @FXML private TextField emailVeld;
    @FXML private PasswordField wachtwoordVeld;
    @FXML private Label foutLabel;
    @FXML private Button inlogKnop;
    @FXML private Hyperlink wachtwoordVergetenLink;
    @FXML private Hyperlink accountMakenLink;

    @FXML
    private void initialize() {
        foutLabel.setText("");
    }

    @FXML
    private void handleInloggen() {
        String email = emailVeld.getText().trim();
        String wachtwoord = wachtwoordVeld.getText();

        if (email.isEmpty() || wachtwoord.isEmpty()) {
            foutLabel.setText("Vul je e-mail en wachtwoord in.");
            return;
        }

        try {
            int id = controleerInlog(email, wachtwoord);
            if (id == -1) {
                foutLabel.setText("E-mail of wachtwoord klopt niet.");
                return;
            }
            Sessie.inloggen(id);
            App.setRoot("main");   // het gebruikersdashboard
        } catch (SQLException e) {
            foutLabel.setText("Kan geen verbinding maken met de database.");
            e.printStackTrace();
        } catch (IOException e) {
            foutLabel.setText("Kan het dashboard niet laden.");
            e.printStackTrace();
        }
    }

    private int controleerInlog(String email, String wachtwoord) throws SQLException {
        String sql = "SELECT gebruikersID FROM gebruiker WHERE email = ? AND wachtwoord = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, wachtwoord);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt("gebruikersID") : -1;
            }
        }
    }

    @FXML
    private void handleWachtwoordVergeten() {
        // TODO
    }

    @FXML
    private void handleNaarAccountMaken() {
        try {
            App.setRoot("account");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}