package AbstrakteKlassen.Fahrzeug;

public abstract class Fahrzeugmarke extends Fahrzeug{

    private String hersteller;
    private double preis;

    public Fahrzeugmarke(String m, double p, int l, double g){
        super(l,p);
        hersteller=m;
        preis=p;
    }
    
    public String getMarke() {
        return this.hersteller;
    }

    public void setMarke(String hersteller) {
        this.hersteller = hersteller;
    }

    public double getPreis() {
        return this.preis;
    }

    public void setPreis(double preis) {
        this.preis = preis;
    }
    public String toString(){ 
        return ("Name="+hersteller+" Preis="+preis+" "+
                super.toString());
    }
    
}
