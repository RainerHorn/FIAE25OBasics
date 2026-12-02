package AbstrakteKlassen.Fahrzeug;

public class Kfz extends Fahrzeugmarke{

    public Kfz(String m, double p, int l, double g) {
        super(m, p, l, g);

    }
    
    public void drive(double km) {
        if (km < 0) {
            System.out.println("Kilometeranzahl muss positiv sein");
            return;
        }
        // Wertminderung berechnen
        double wertminderung = km * 0.30;
        setPreis(getPreis() - wertminderung);
        super.drive(km);
    }

    public void drive(double kmh, double zeit) {
        if (kmh < 0) {
            System.out.println("Geschwindigkeit muss positiv sein");
            return;
        }
        // Wertminderung berechnen
        drive(kmh*zeit);

    }

    @Override
    public int getTopSpeed() {
        return 250;
    }
}

