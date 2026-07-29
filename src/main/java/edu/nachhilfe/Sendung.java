package edu.nachhilfe;

// ABSTRAKTE KLASSE:
// Von Sendung kann kein direktes Objekt erzeugt werden.
public abstract class Sendung {

    // EINKAPSELUNG:
    // Die Attribute sind von außen nicht direkt zugänglich.
    private final String sendungsNummer;
    private final double gewichtKg;

    public Sendung(String sendungsNummer, double gewichtKg) {
        if (sendungsNummer == null || sendungsNummer.isBlank()) {
            throw new IllegalArgumentException(
                    "Die Sendungsnummer darf nicht leer sein."
            );
        }

        if (gewichtKg <= 0) {
            throw new IllegalArgumentException(
                    "Das Gewicht muss größer als 0 sein."
            );
        }

        this.sendungsNummer = sendungsNummer;
        this.gewichtKg = gewichtKg;
    }

    public String getSendungsNummer() {
        return sendungsNummer;
    }

    public double getGewichtKg() {
        return gewichtKg;
    }

    // ABSTRAKTE METHODEN:
    // Die konkreten Unterklassen müssen sie implementieren.
    public abstract double berechnePreis();

    public abstract String getArt();

    public void druckeInformationen() {
        System.out.println("Sendungsnummer: " + sendungsNummer);

        // DYNAMISCHE POLYMORPHIE:
        // Die tatsächlich ausgeführte Methode hängt vom Objekttyp ab.
        System.out.println("Art: " + getArt());
        System.out.println("Gewicht: " + gewichtKg + " kg");

        System.out.printf(
                "Versandpreis: %.2f €%n",
                berechnePreis()
        );
    }
}