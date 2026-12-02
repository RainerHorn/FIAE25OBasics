package Transportmittel;

public abstract class Transportmittel {

    private final String fahrzeugNummer;

    public Transportmittel(String fahrzeugNummer) {
        this.fahrzeugNummer = fahrzeugNummer;
    }

    public String getFahrzeugNummer() {
        return fahrzeugNummer;
    }

    public abstract void bucheFahrt(String startOrt, String zielOrt, String datum) ;
    

    public static void main(String[] args) {
        Transportmittel auto = new Auto("A123", 7);
        Transportmittel flugzeug = new Flugzeug("F456", "Business");
        Transportmittel zug = new Zug("Z789", "Abteil");
        //Transportmittel allgemein = new Transportmittel("T000");

        try {
            auto.bucheFahrt("Berlin", "München", "2024-07-01");
            flugzeug.bucheFahrt("Frankfurt", "New York", "2024-08-15");
            zug.bucheFahrt("Hamburg", "Köln", "2024-09-10");
          //  allgemein.bucheFahrt("Berlin", "Hamburg", "2024-10-01");
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
    }
}