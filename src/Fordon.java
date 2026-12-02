public abstract class Fordon {

    private final String registreringsNr;
    private final int maxHastighet;
    private final int maxPassagerare;
    private int antalPassagerare;
    private static int antalFordon = 0;

    public Fordon(String registreringsNr, int maxHastighet, int maxPassagerare) {
        this.registreringsNr = registreringsNr;
        this.maxHastighet = maxHastighet;
        this.maxPassagerare = maxPassagerare;
        this.antalPassagerare = 0;
        antalFordon++;
    }

    public boolean taBortPassagerare(int antal) {
        if (antalPassagerare - antal >= 0) {
            antalPassagerare -= antal;
            return true;
        }
        return false;
    }

    public boolean laggTillPassagerare(int antal) {
        if (antalPassagerare + antal <= maxPassagerare) {
            antalPassagerare += antal;
            return true;
        }

        int forMycket = (antalPassagerare + antal) - maxPassagerare;

        System.out.println(
                "För många passagerare i " + registreringsNr +
                        "! " + forMycket + " för mycket i fordonet."
        );

        return false;
    }

    public String getRegistreringsNr() {
        return registreringsNr;
    }

    public int getMaxHastighet() {
        return maxHastighet;
    }

    public int getMaxPassagerare() {
        return maxPassagerare;
    }

    public int getAntalPassagerare() {
        return antalPassagerare;
    }

    public static int getAntalFordon() {
        return antalFordon;
    }

    public abstract void framfor();

    public void visa() {
        System.out.println(
                registreringsNr +
                        ", passagerare: " + antalPassagerare +
                        "/" + maxPassagerare +
                        ", maxhastighet: " + maxHastighet);
    }
}