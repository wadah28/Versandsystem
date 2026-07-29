package edu.nachhilfe;

// VERERBUNG:
// Brief ist eine spezielle Sendung.
public class Brief extends Sendung {

    // EINKAPSELUNG
    private final boolean einschreiben;

    public Brief(
            String sendungsNummer,
            double gewichtKg,
            boolean einschreiben
    ) {
        // Konstruktor der Oberklasse aufrufen.
        super(sendungsNummer, gewichtKg);

        this.einschreiben = einschreiben;
    }

    public boolean istEinschreiben() {
        return einschreiben;
    }

    // IMPLEMENTIERUNG DER ABSTRAKTEN METHODE
    @Override
    public double berechnePreis() {
        double preis = 1.10 + getGewichtKg() * 0.80;

        if (einschreiben) {
            preis += 2.50;
        }

        return preis;
    }

    @Override
    public String getArt() {
        return "Brief";
    }
}