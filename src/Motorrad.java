public class Motorrad extends Fahrzeug {
    private double platzbedarf;
    private double gebueren ;

    public Motorrad(String kennzeichen) {
        super(kennzeichen);
        this.platzbedarf = 0.5;
        this.gebueren = 2.0;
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
