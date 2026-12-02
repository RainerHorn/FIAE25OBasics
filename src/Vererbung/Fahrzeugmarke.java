package Vererbung;

import KlassenAnlegen.Fahrzeug;

public class Fahrzeugmarke extends Fahrzeug{
    private double preis;
	private String hersteller;
    
    public Fahrzeugmarke(double gewicht)
    {
        super(gewicht);
    }
    
    public Fahrzeugmarke(double gewicht, long laufleistung)
    {
        super(gewicht, laufleistung);
    }
    public Fahrzeugmarke(double gewicht, long laufleistung, String hersteller, double preis)
    {
        super(gewicht, laufleistung);
        this.hersteller = hersteller;
        this.preis = preis;
    }
    
    public Fahrzeugmarke() {};

    public double getPreis() {
        return preis;
    }

    public String getHersteller() {
        return hersteller;
    }

    public void setHersteller(String hersteller) {
        this.hersteller = hersteller;
    }

    public void setPreis(double preis) {
        this.preis = preis;
    }
    public String toString(){
        return "Hersteller="+getHersteller()+" Preis="+getPreis()+" "+super.toString();
    }
    
}
