package AbstrakteKlassen.Fahrzeug;

public class Mofa extends Fahrzeugmarke{

    public Mofa(String m, double p, int l, double g) {
        super(m, p, l, g);
     }

    @Override
    public int getTopSpeed() {
        return 30;
    }
     
    
}
