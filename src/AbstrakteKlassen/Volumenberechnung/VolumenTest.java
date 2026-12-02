package AbstrakteKlassen.Volumenberechnung;

import java.util.ArrayList;
import java.util.List;

public class VolumenTest {
    public static void main(String[] args) {
        // Eine Liste vom Typ der abstrakten Oberklasse nimmt alle Unterklassen auf
        List<VolumenAbstract> koerper = new ArrayList<>();

        koerper.add(new Pyramide(4, 6));
        koerper.add(new Pyramide(10, 3));
        koerper.add(new Pyramide(2.5, 8));
        koerper.add(new Pyramide(7, 7));
        koerper.add(new Kegel(3, 5));
        koerper.add(new Kegel(1, 10));
        koerper.add(new Kegel(6, 2));
        koerper.add(new Tetraeder(5, 0));
        koerper.add(new Tetraeder(3, 0));
        koerper.add(new Tetraeder(8.5, 0));

        double summe = 0;
        VolumenAbstract groesster = koerper.get(0);

        System.out.println("Anzahl Körper: " + koerper.size());
        System.out.println("---------------------------------------------");
        for (VolumenAbstract k : koerper) {
            // Polymorphie: Es wird jeweils getVolume() der konkreten Klasse aufgerufen
            System.out.println(k);
            summe += k.getVolume();
            if (k.getVolume() > groesster.getVolume()) {
                groesster = k;
            }
        }
        System.out.println("---------------------------------------------");
        System.out.printf(java.util.Locale.US, "Gesamtvolumen: %.2f%n", summe);
        System.out.println("Größter Körper: " + groesster);
    }
}
