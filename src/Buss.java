public class Buss extends Fordon {

    public Buss(String registreringsNr) {
        super(registreringsNr, 100, 50);
    }

    @Override
    public void framfor() {
        System.out.println("Bussen kör enligt tidtabell.");
    }
}