package AbstrakteKlassen.Volumenberechnung;

public class Pyramide extends VolumenAbstract{
    public Pyramide(double seite, double hoehe){
      setLaenge(seite);
      setHoehe(hoehe);
    }
 
    public double getVolume(){
      double a = getLaenge();
      return (a*a*getHoehe()/3.0);
    }
 
    public String toString(){
      return String.format(java.util.Locale.US, "Quadratische Pyramide: Kantenlänge a: %.2f, Höhe: %.2f, Volumen: %.2f", getLaenge(), getHoehe(), getVolume());
    }  
}


