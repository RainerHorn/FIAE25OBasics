package AbstrakteKlassen.Fahrzeug;
public class ObjTrainer {
    
public static void main(String[] args) {
ObjTrainer o = new ObjTrainer ();
}

public ObjTrainer(){

    Fahrzeug f1 = new Kfz("VW", 20000, 4, 1500);
    Fahrzeug f2 = new Mofa("Piaggio", 1500, 2, 100);
    Fahrzeug f3 = new Fahrrad2("Bulls", 500, 2, 45);

    System.out.println(f1);
    System.out.println(f2);
    System.out.println(f3);

    f1.drive(200,1);
    f2.drive(2, 30);
    f3.drive(10);

    System.out.println(f1);
    System.out.println(f2);
    System.out.println(f3);
}
}