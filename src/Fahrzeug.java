import java.time.LocalDateTime;

public abstract class  Fahrzeug implements Berechenbar, Parkbar {

    private String kennzeichen;
    private LocalDateTime einfahrtzeit;

    public Fahrzeug(String kennzeichen) {
        setKennzeichen(kennzeichen);
        setEinfahrtzeit(einfahrtzeit);
    }

    public String getKennzeichen() {
        return kennzeichen;
    }

    public  void setKennzeichen(String kennzeichen) {
        this.kennzeichen = kennzeichen;
    }

    public LocalDateTime getEinfahrtzeit() {
        return einfahrtzeit;
    }

    public void getKennzeichen(String kennzeichen) {
        this.kennzeichen = kennzeichen;
    }

    public void setEinfahrtzeit(LocalDateTime einfahrtzeit) {
        this.einfahrtzeit = einfahrtzeit;
    }


}
