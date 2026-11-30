public class Lastbil extends Fordon {

    public Lastbil(String registreringsNr) {
        super(registreringsNr, 80, 2);
    }

    @Override
    public void framfor() {
        System.out.println("Lastbilen transporterar gods.");
    }
}