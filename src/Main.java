public class Main {
    public static void main(String[] args) {

        Buss buss = new Buss("ABC123");
        Personbil bil = new Personbil("XYZ789");
        Lastbil lastbil = new Lastbil("DEF456");

        buss.laggTillPassagerare(20);
        bil.laggTillPassagerare(4);
        lastbil.laggTillPassagerare(2);

        buss.visa();
        bil.visa();
        lastbil.visa();

        buss.framfor();
        bil.framfor();
        lastbil.framfor();
    }
}