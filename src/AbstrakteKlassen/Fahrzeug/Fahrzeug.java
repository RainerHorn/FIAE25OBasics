package AbstrakteKlassen.Fahrzeug;

public abstract  class Fahrzeug {
	private double gewicht;
	private int laufleistung;

	public Fahrzeug(int laufleistung, double gewicht){
		this.laufleistung=laufleistung;
		this.gewicht=gewicht;
	}
	public abstract int getTopSpeed();

	public double getGewicht() {
		return gewicht;
	}
	
	public void setGewicht(double gewicht) {
		this.gewicht = gewicht;
	}
	public long getLaufleistung() {
		return laufleistung;
	}
	
	public String toString() {
		//return(String.format(" Gewicht: %.1f Laufleistung: %d", getGewicht(), getLaufleistung()));
		return "Laufleistung="+getLaufleistung()+" Gewicht="+getGewicht();
	}

	public void drive(double km){
		laufleistung+=km;
	}

	public void drive(double dauer, double geschwindigkeit) 
    {
		if (geschwindigkeit > getTopSpeed())
		{
			System.out.println("Du bist zu schnell: Max:"+getTopSpeed()+"km/h, akt:"+geschwindigkeit+"km/h");
		}
		drive(dauer * geschwindigkeit);
	}
   
   
	
}
