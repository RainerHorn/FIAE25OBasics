package Transportmittel;

class Zug extends Transportmittel {

    private String wagenTyp;

    public Zug(String fahrzeugNummer, String wagenTyp) {
        super(fahrzeugNummer);
        this.wagenTyp = wagenTyp;
    }

    @Override
    public void bucheFahrt(String startOrt, String zielOrt, String datum) {
        System.out.println(
            "Zug mit Nummer " + getFahrzeugNummer()
            + " wurde von " + startOrt
            + " nach " + zielOrt
            + " am " + datum
            + " im " + wagenTyp + " Wagen gebucht."
        );
    }
}