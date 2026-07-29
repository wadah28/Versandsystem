package edu.nachhilfe;

// MEHRSTUFIGE VERERBUNG:
// ExpressPaket erbt von Paket.
// Paket erbt von Sendung.
public class ExpressPaket extends Paket {

    // EINKAPSELUNG
    private final int garantierteTage;

    public ExpressPaket(
            String sendungsNummer,
            double gewichtKg,
            double warenwert,
            int garantierteTage
    ) {
        super(sendungsNummer, gewichtKg, warenwert);

        if (garantierteTage <= 0) {
            throw new IllegalArgumentException(
                    "Die garantierten Tage müssen größer als 0 sein."
            );
        }

        this.garantierteTage = garantierteTage;
    }

    public int getGarantierteTage() {
        return garantierteTage;
    }

    // Überschreibt die Methode aus Paket.
    @Override
    public double berechnePreis() {
        return 8.00 + getGewichtKg() * 2.00;
    }

    // Überschreibt die geerbte Interface-Implementierung.
    @Override
    public double berechneVersicherungskosten() {
        return getWarenwert() * 0.05;
    }

    @Override
    public String getArt() {
        return "Expresspaket";
    }
}