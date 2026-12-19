package nl.dreamteam;

public class Sessie {

    private static int gebruikersId = -1;

    public static void inloggen(int id) {
        gebruikersId = id;
    }

    public static void uitloggen() {
        gebruikersId = -1;
    }

    public static boolean isIngelogd() {
        return gebruikersId != -1;
    }

    public static int getGebruikersId() {
        return gebruikersId;
    }
}