public class LKW extends Fahrzeug {
    private double platzbedarf;
    private double gebueren ;

    public LKW(String kennzeichen) {
        super(kennzeichen);
        this.platzbedarf = 4;
        this.gebueren = 7.5;
    }

    @Override
    public double getPlatzbedarf() {
        return platzbedarf;
    }

    @Override
    public double berechneGebueren(long minuten) {
        double stunden = minuten / 60;
        return stunden * gebueren;
    }
}
