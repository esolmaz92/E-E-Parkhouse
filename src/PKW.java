public class PKW extends Fahrzeug  {
    private double platzbedarf;
    private double gebueren ;


    public PKW(String kennzeichen) {
        super(kennzeichen);
        this.platzbedarf = 1.0;
        this.gebueren = 4.0;
    }
@Override
public double getPlatzbedarf(){
        return platzbedarf;
}




    @Override
    public double berechneGebueren(long minuten) {
        double stunden = minuten / 60;
        return stunden * gebueren;
    }
}






