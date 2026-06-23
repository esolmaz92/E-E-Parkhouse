import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Parkhaus {

    private double gesammtkapazitaet;
    private double belegtePlaezte;
    private List<Fahrzeug> geparkteFahrzeuge;

    public Parkhaus(double gesammtkapazitaet) {
        this.gesammtkapazitaet = gesammtkapazitaet;
        this.geparkteFahrzeuge = new ArrayList<>();
        this.belegtePlaezte = 0.0;
    }

    public void einparken(Fahrzeug fahrzeug) throws ParkhausVollException {
        if (belegtePlaezte + fahrzeug.getPlatzbedarf() > gesammtkapazitaet) {
            throw new ParkhausVollException("Leider sind wir aktuell zu voll! Die Gesammtkapazität beträgt: "
                    + gesammtkapazitaet + " Das Fahrzeug mit dem Kennzeichen: "
                    + fahrzeug.getKennzeichen() + " hat eine Wartezeit von ca. 10 Minuten");
        }
        geparkteFahrzeuge.add(fahrzeug);
        belegtePlaezte += fahrzeug.getPlatzbedarf();
    }

    public double ausparken(String kennzeichen) throws FahrzeugNichtGefundenException {
        Fahrzeug fahrzeug = findeFahrzeug(kennzeichen);

        geparkteFahrzeuge.remove(fahrzeug);
        belegtePlaezte -= fahrzeug.getPlatzbedarf();

        long minuten = Duration.between(fahrzeug.getEinfahrtzeit(), LocalDateTime.now()).toMinutes();
        double gebuehr = fahrzeug.berechneGebueren(minuten);

        return gebuehr;
    }

    private Fahrzeug findeFahrzeug(String kennzeichen) throws FahrzeugNichtGefundenException {
        for (Fahrzeug f : geparkteFahrzeuge) {
            if (f.getKennzeichen().equals(kennzeichen)) {
                return f;
            }
        }
        throw new FahrzeugNichtGefundenException("Fahrzeug mit Kennzeichen: " + kennzeichen + " konnte nicht gefunden werden.");
    }

    public double getGesamtkapazitaet() {
        return gesammtkapazitaet;
    }

    public void setGesamtkapazitaet(double gesammtkapazitaet) {
        this.gesammtkapazitaet = gesammtkapazitaet;
    }

    public double getBelegtePlaezte() {
        return belegtePlaezte;
    }

    public void setBelegtePlaezte(double belegtePlaezte) {
        this.belegtePlaezte = belegtePlaezte;
    }

    public List<Fahrzeug> getGeparkteFahrzeuge() {
        return geparkteFahrzeuge;
    }

    public void setGeparkteFahrzeuge(List<Fahrzeug> geparkteFahrzeuge) {
        this.geparkteFahrzeuge = geparkteFahrzeuge;
    }

    public double getFreiePlaetze() {
        return gesammtkapazitaet - belegtePlaezte;
    }
}