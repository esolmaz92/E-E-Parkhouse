import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        Parkhaus parkhaus = new Parkhaus(20.0);
        boolean laeuft = true;

        while (laeuft) {
            String auswahl = JOptionPane.showInputDialog(null,
                    "1. Fahrzeug einparken\n" +
                            "2. Fahrzeug ausparken\n" +
                            "3. Status anzeigen\n" +
                            "4. Geparkte Fahrzeuge anzeigen\n" +
                            "0. Beenden",
                    "Parkhaus-Verwaltung",
                    JOptionPane.PLAIN_MESSAGE);

            if (auswahl == null) {
                break;
            }

            switch (auswahl) {
                case "1" -> einparkenMenu(parkhaus);
                case "2" -> ausparkenMenu(parkhaus);
                case "3" -> statusAnzeigen(parkhaus);
                case "4" -> fahrzeugeAnzeigen(parkhaus);
                case "0" -> laeuft = false;
                default -> JOptionPane.showMessageDialog(null, "Ungültige Auswahl.");
            }
        }

        JOptionPane.showMessageDialog(null, "Programm beendet.");
    }

    private static void einparkenMenu(Parkhaus parkhaus) {
        String typ = JOptionPane.showInputDialog(null,
                "Fahrzeugtyp:\n1 = PKW\n2 = Motorrad\n3 = LKW");
        if (typ == null) return;

        String kennzeichen = JOptionPane.showInputDialog(null, "Kennzeichen:");
        if (kennzeichen == null) return;

        Fahrzeug fahrzeug = switch (typ) {
            case "1" -> new PKW(kennzeichen);
            case "2" -> new Motorrad(kennzeichen);
            case "3" -> new LKW(kennzeichen);
            default -> null;
        };

        if (fahrzeug == null) {
            JOptionPane.showMessageDialog(null, "Ungültiger Fahrzeugtyp.");
            return;
        }

        try {
            parkhaus.einparken(fahrzeug);
            JOptionPane.showMessageDialog(null, fahrzeug.getKennzeichen() + " erfolgreich eingeparkt.");
        } catch (ParkhausVollException e) {
            JOptionPane.showMessageDialog(null, "Fehler: " + e.getMessage());
        }
    }

    private static void ausparkenMenu(Parkhaus parkhaus) {
        String kennzeichen = JOptionPane.showInputDialog(null, "Kennzeichen:");
        if (kennzeichen == null) return;

        try {
            double gebuehr = parkhaus.ausparken(kennzeichen);
            JOptionPane.showMessageDialog(null, String.format("Fahrzeug ausgeparkt. Gebühr: %.2f EUR", gebuehr));
        } catch (FahrzeugNichtGefundenException e) {
            JOptionPane.showMessageDialog(null, "Fehler: " + e.getMessage());
        }
    }

    private static void statusAnzeigen(Parkhaus parkhaus) {
        String text = String.format("Kapazität: %.1f%nBelegt: %.1f%nFrei: %.1f",
                parkhaus.getGesamtkapazitaet(),
                parkhaus.getBelegtePlaezte(),
                parkhaus.getFreiePlaetze());
        JOptionPane.showMessageDialog(null, text);
    }

    private static void fahrzeugeAnzeigen(Parkhaus parkhaus) {
        if (parkhaus.getGeparkteFahrzeuge().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Keine Fahrzeuge geparkt.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        parkhaus.getGeparkteFahrzeuge().forEach(f -> sb.append(f).append("\n"));
        JOptionPane.showMessageDialog(null, sb.toString());
    }
}