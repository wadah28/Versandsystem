package edu.nachhilfe;

// VERERBUNG:
// Paket erbt von Sendung.
//
// INTERFACE-IMPLEMENTIERUNG:
// Paket implementiert das Interface Versicherbar.
public class Paket extends Sendung implements Versicherbar {

    // EINKAPSELUNG
    private final double warenwert;

    public Paket(
            String sendungsNummer,
            double gewichtKg,
            double warenwert
    ) {
        super(sendungsNummer, gewichtKg);

        if (warenwert < 0) {
            throw new IllegalArgumentException(
                    "Der Warenwert darf nicht negativ sein."
            );
        }

        this.warenwert = warenwert;
    }

    public double getWarenwert() {
        return warenwert;
    }

    @Override
    public double berechnePreis() {
        return 4.50 + getGewichtKg() * 1.20;
    }

    // IMPLEMENTIERUNG DER INTERFACE-METHODE
    @Override
    public double berechneVersicherungskosten() {
        return warenwert * 0.02;
    }

    @Override
    public String getArt() {
        return "Paket";
    }
}