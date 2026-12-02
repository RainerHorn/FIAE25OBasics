package AbstrakteKlassen.Volumenberechnung;

public abstract class VolumenAbstract {
    private double laenge;
    private double hoehe;


    public void setLaenge(double laenge)
    {
        this.laenge=laenge;
    }

    public void setHoehe(double hoehe)
    {
        this.hoehe=hoehe;
    }
    public double getLaenge(){
        return laenge;
    }
    public double getHoehe(){
        return hoehe;
    }
    public abstract double getVolume();
}



