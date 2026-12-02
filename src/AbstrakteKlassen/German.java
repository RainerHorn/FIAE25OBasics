package AbstrakteKlassen;

public class German extends Language {
    public German() {
        super("German");
    }

    @Override
    public String SayHello() {
        return "Hallo!";
    }
    
}
