package Transportmittel;

class Flugzeug extends Transportmittel {

    private String klasse;

    public Flugzeug(String fahrzeugNummer, String klasse) {
        super(fahrzeugNummer);
        this.klasse = klasse;
    }

    @Override
    public void bucheFahrt(String startOrt, String zielOrt, String datum) {
        System.out.println(
            "Flugzeug mit Nummer " + getFahrzeugNummer()
            + " wurde von " + startOrt
            + " nach " + zielOrt
            + " am " + datum
            + " in der " + klasse + " Klasse gebucht."
        );
    }
}