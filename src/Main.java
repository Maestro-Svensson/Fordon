public class Main {

    public static void korFordon(Fordon fordon) {
        fordon.framfor();
    }

    public static void main(String[] args) {

        Buss buss = new Buss("ABC123");
        Personbil bil = new Personbil("XYZ789");
        Lastbil lastbil = new Lastbil("DEF456");

        buss.laggTillPassagerare(20);
        bil.laggTillPassagerare(4);
        lastbil.laggTillPassagerare(2);

        if (!bil.laggTillPassagerare(10)) {
            System.out.println("För många passagerare! Ändringen stoppades.");
        }

        Fordon[] fordon = {buss, bil, lastbil};

        for (int i = 0; i < fordon.length; i++) {
            fordon[i].visa();
        }

        korFordon(buss);
        korFordon(bil);
        korFordon(lastbil);

        System.out.println("Antal fordon: " + Fordon.getAntalFordon());
    }
}