package AbstrakteKlassen.Volumenberechnung;

public class Tetraeder extends VolumenAbstract {
      public Tetraeder(double seite, double hoehe){
      setLaenge(seite);
      setHoehe(hoehe);
    }
    public double getVolume(){
      double seite = getLaenge();
      return (seite*seite*seite /12.0 *1.4142);
    }

    public String toString(){
      return String.format(java.util.Locale.US, "Tetraeder: Kantenlänge a: %.2f, Volumen: %.2f", getLaenge(), getVolume());
    }

}
