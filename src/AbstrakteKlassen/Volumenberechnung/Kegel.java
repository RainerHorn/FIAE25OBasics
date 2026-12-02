package AbstrakteKlassen.Volumenberechnung;

public class Kegel extends VolumenAbstract {
    public Kegel(double seite, double hoehe){
        setLaenge(seite);
        setHoehe(hoehe);
      }

  @Override
    public double getVolume(){
      double s = getLaenge();
      return (s*s*getHoehe()/3.0*3.1415);
    }

    public String toString(){
       return String.format(java.util.Locale.US, "Kegel: Radius r: %.2f, Höhe: %.2f, Volumen: %.2f", getLaenge(), getHoehe(), getVolume());
    }
}
