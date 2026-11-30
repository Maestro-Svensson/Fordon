public class Personbil extends Fordon {

    public Personbil(String registreringsNr) {
        super(registreringsNr, 120, 5);
    }

    @Override
    public void framfor() {
        System.out.println("Personbilen kör på vägen.");
    }
}