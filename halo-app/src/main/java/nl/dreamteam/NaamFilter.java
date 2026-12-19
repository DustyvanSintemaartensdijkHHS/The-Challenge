package nl.dreamteam;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.HashSet;
import java.util.Set;

/** Controleert of een naam een scheldwoord of ander ongepast woord bevat. */
public class NaamFilter {

    private static final Set<String> VERBODEN = new HashSet<>();

    // Korte woorden alleen als los woord blokkeren, anders blokkeer je
    // onschuldige namen (denk aan "Assen" of "Klaas").
    private static final int MIN_LENGTE_DEELSTRING = 5;

    static {
        laad("scheldwoorden_nl.txt");
        laad("scheldwoorden_en.txt");
    }

    private static void laad(String bestand) {
        try (InputStream in = NaamFilter.class.getResourceAsStream(bestand)) {
            if (in == null) {
                System.err.println("Waarschuwing: " + bestand + " niet gevonden, het filter is onvolledig.");
                return;
            }
            try (BufferedReader lezer = new BufferedReader(
                    new InputStreamReader(in, StandardCharsets.UTF_8))) {
                String regel;
                while ((regel = lezer.readLine()) != null) {
                    String woord = normaliseer(regel);
                    if (!woord.isEmpty()) {
                        VERBODEN.add(woord);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Kleine letters, geen accenten, cijfers/tekens terug naar letters, rest weg. */
    private static String normaliseer(String tekst) {
        String s = Normalizer.normalize(tekst.toLowerCase(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        s = s.replace('0', 'o').replace('1', 'i').replace('3', 'e')
             .replace('4', 'a').replace('5', 's').replace('7', 't')
             .replace('@', 'a').replace('$', 's').replace('!', 'i');
        return s.replaceAll("[^a-z]", "");
    }

    /** True als de tekst een ongepast woord bevat. */
    public static boolean isOngepast(String tekst) {
        if (tekst == null || tekst.isBlank()) {
            return false;
        }

        // 1. Elk los woord (gesplitst op spaties, punten, streepjes, enz.)
        for (String deel : tekst.split("[^\\p{L}\\p{N}@$!]+")) {
            if (VERBODEN.contains(normaliseer(deel))) {
                return true;
            }
        }

        // 2. Alles aan elkaar ("k.u.t" of "kut_man"): lange woorden mogen overal in zitten
        String aaneen = normaliseer(tekst);
        for (String verboden : VERBODEN) {
            if (verboden.length() >= MIN_LENGTE_DEELSTRING && aaneen.contains(verboden)) {
                return true;
            }
        }
        return false;
    }
}