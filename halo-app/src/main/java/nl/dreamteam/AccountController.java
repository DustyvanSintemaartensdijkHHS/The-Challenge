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
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;

/** Controller voor account.fxml: een nieuw account aanmaken. */
public class AccountController {

    @FXML private TextField emailVeld;
    @FXML private PasswordField wachtwoordVeld;
    @FXML private Label foutLabel;
    @FXML private Button accountMakenKnop;
    @FXML private Hyperlink naarInlogLink;

    @FXML
    private void initialize() {
        foutLabel.setText("");
    }

    @FXML
    private void handleAccountMaken() {
        String email = emailVeld.getText().trim();
        String wachtwoord = wachtwoordVeld.getText();

        if (email.isEmpty() || wachtwoord.isEmpty()) {
            foutLabel.setText("Vul je e-mail en wachtwoord in.");
            return;
        }
        if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            foutLabel.setText("Dit is geen geldig e-mailadres.");
            return;
        }
        if (wachtwoord.length() < 8) {
            foutLabel.setText("Je wachtwoord moet minimaal 8 tekens zijn.");
            return;
        }

        try {
            if (emailBestaatAl(email)) {
                foutLabel.setText("Er bestaat al een account met dit e-mailadres.");
                return;
            }
            int id = maakGebruiker(email, wachtwoord);
            Sessie.inloggen(id);        // direct ingelogd na het aanmaken
            App.setRoot("main");
        } catch (SQLIntegrityConstraintViolationException e) {
            foutLabel.setText("Dit account bestaat al of de gebruikersnaam is bezet.");
            e.printStackTrace();
        } catch (SQLException e) {
            foutLabel.setText("Kan geen verbinding maken met de database.");
            e.printStackTrace();
        } catch (IOException e) {
            foutLabel.setText("Kan het dashboard niet laden.");
            e.printStackTrace();
        }
    }

    private boolean emailBestaatAl(String email) throws SQLException {
        String sql = "SELECT 1 FROM gebruiker WHERE email = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    /** Slaat de gebruiker op en geeft het nieuwe gebruikersID terug. */
    private int maakGebruiker(String email, String wachtwoord) throws SQLException {
        // Het formulier vraagt alleen e-mail en wachtwoord, dus naam en
        // gebruikersnaam vullen we voorlopig met het deel voor de @.
        String naam = email.substring(0, email.indexOf('@'));

        String sql = "INSERT INTO gebruiker (appID, naam, gebruikersnaam, email, wachtwoord, punten, level) "
                   + "VALUES (1, ?, ?, ?, ?, 0, 1)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, naam);
            ps.setString(2, naam);
            ps.setString(3, email);
            ps.setString(4, wachtwoord);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
                throw new SQLException("Geen gebruikersID teruggekregen.");
            }
        }
    }

    @FXML
    private void handleNaarInloggen() {
        try {
            App.setRoot("inlog");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}