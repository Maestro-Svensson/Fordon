public class Fordon {
    private final String registreringsNr;
    private final int maxHastighet;
    private final int maxPassagerare;
    private int antalPassagerare;

    public Fordon(String registreringsNr, int maxHastighet, int maxPassagerare) {
        this.registreringsNr = registreringsNr;
        this.maxHastighet = maxHastighet;
        this.maxPassagerare = maxPassagerare;
        this.antalPassagerare = 0;
    }

    public boolean laggTillPassagerare(int antal) {
        if (antalPassagerare + antal <= maxPassagerare) {
            antalPassagerare += antal;
            return true;
        }
        return false;
    }

    public boolean taBortPassagerare(int antal) {
        if (antalPassagerare - antal >= 0) {
            antalPassagerare -= antal;
            return true;
        }
        return false;
    }

    public void framfor() {
        System.out.println("Fordonet framförs.");
    }

    public void visa() {
        System.out.println(
                registreringsNr +
                        ", passagerare: " + antalPassagerare +
                        "/" + maxPassagerare +
                        ", maxhastighet: " + maxHastighet);
    }
}
