package Transportmittel;
class Auto extends Transportmittel {

    private int mietTage;

    public Auto(String fahrzeugNummer, int mietTage) {
        super(fahrzeugNummer);
        this.mietTage = mietTage;
    }

    @Override
    public void bucheFahrt(String startOrt, String zielOrt, String datum) {
        System.out.println(
            "Auto mit Nummer " + getFahrzeugNummer()
            + " wurde von " + startOrt
            + " nach " + zielOrt
            + " am " + datum
            + " für " + mietTage + " Tage gebucht."
        );
    }
}