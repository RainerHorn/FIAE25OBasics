package AbstrakteKlassen.Fahrzeug;

public class Fahrrad2 extends Fahrzeugmarke{

    public Fahrrad2(String m, double p, int l, double g) {
        super(m, p, l, g);
     }

    @Override
    public int getTopSpeed() {
        return 70;
    }
     
    
}
