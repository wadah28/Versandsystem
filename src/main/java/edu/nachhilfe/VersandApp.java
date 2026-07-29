package edu.nachhilfe;

import java.util.ArrayList;
import java.util.List;

public class VersandApp {

    public static void main(String[] args) {

        // Statischer Typ: Sendung
        // Dynamischer Typ: Brief
        Sendung sendung1 =
                new Brief("B-1001", 0.5, true);

        // Statischer Typ: Sendung
        // Dynamischer Typ: Paket
        Sendung sendung2 =
                new Paket("P-2001", 5.0, 300.0);

        // Statischer Typ: Sendung
        // Dynamischer Typ: ExpressPaket
        Sendung sendung3 =
                new ExpressPaket(
                        "E-3001",
                        4.0,
                        500.0,
                        1
                );

        // POLYMORPHE LISTE:
        // Der statische Elementtyp ist Sendung.
        List<Sendung> sendungen = new ArrayList<>();

        sendungen.add(sendung1);
        sendungen.add(sendung2);
        sendungen.add(sendung3);

        // DYNAMISCHE POLYMORPHIE:
        // Java wählt die Methoden anhand des dynamischen Typs aus.
        for (Sendung sendung : sendungen) {
            sendung.druckeInformationen();
            System.out.println("--------------------");
        }

        // Statischer Typ: Versicherbar
        // Dynamischer Typ: Paket
        Versicherbar versicherung1 =
                new Paket("P-4001", 3.0, 1000.0);

        // Statischer Typ: Versicherbar
        // Dynamischer Typ: ExpressPaket
        Versicherbar versicherung2 =
                new ExpressPaket(
                        "E-4002",
                        3.0,
                        1000.0,
                        1
                );

        // INTERFACE-POLYMORPHIE
        List<Versicherbar> versicherbareSendungen =
                new ArrayList<>();

        versicherbareSendungen.add(versicherung1);
        versicherbareSendungen.add(versicherung2);

        for (Versicherbar versicherbar : versicherbareSendungen) {
            System.out.printf(
                    "Versicherungskosten: %.2f €%n",
                    versicherbar.berechneVersicherungskosten()
            );
        }
    }
}