package agh.po.symulator;

public class Main {
    public static void main(String[] args) {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzeglo - nie wiem jakie sa rodzaje", 12.5, 800.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manualna 5-biegowa", 45.0, 2500.0, sprzeglo);
        Silnik silnik = new Silnik("1.9 TDI", 150.0, 5000.0);
        Pozycja start = new Pozycja(0, 0);

        Samochod dylizans = new Samochod("KR 42067", "Seat Toledo", 230.0, silnik, skrzynia, start);

        dylizans.wlacz();
        dylizans.wcisnijSprzeglo();
        try {
            dylizans.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        dylizans.zwolnijSprzeglo();
        dylizans.zwiekszObroty();
        dylizans.zwiekszObroty();

        dylizans.jedzDo(new Pozycja(100, 100));
        for (int i = 0; i < 10; i++) {
            System.out.println("Pozycja: " + dylizans.getAktualnaPozycja().getPozycja());
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
