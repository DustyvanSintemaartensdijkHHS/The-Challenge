package nl.dreamteam;

import javafx.concurrent.ScheduledService;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.util.Duration;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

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

    private ScheduledService<int[]> statsService;

    @FXML
    private void initialize() {
        statsService = new ScheduledService<>() {
            @Override
            protected Task<int[]> createTask() {
                return new Task<>() {
                    @Override
                    protected int[] call() throws Exception {
                        return haalStatsOp();
                    }
                };
            }
        };
        statsService.setPeriod(Duration.seconds(2));
        statsService.setOnSucceeded(e -> {
            int[] stats = statsService.getValue();
            puntenLabel.setText(String.valueOf(stats[0]));
            levelLabel.setText(String.valueOf(stats[1]));
        });
        statsService.setOnFailed(e -> statsService.getException().printStackTrace());

        // Stoppen zodra dit scherm niet meer zichtbaar is (bijv. na uitloggen)
        puntenLabel.sceneProperty().addListener((obs, oud, nieuw) -> {
            if (nieuw == null) statsService.cancel();
        });

        statsService.start();
    }

    /** Geeft {punten, level} van de ingelogde gebruiker. */
    private int[] haalStatsOp() throws Exception {
        String sql = "SELECT punten, level FROM gebruiker WHERE gebruikersID = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Sessie.getGebruikersId());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next()
                        ? new int[]{rs.getInt("punten"), rs.getInt("level")}
                        : new int[]{0, 0};
            }
        }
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