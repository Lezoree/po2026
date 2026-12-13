package agh.po.symulator;

public class Main {
    public static void main(String[] args) {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzeglo - nie wiem jakie sa rodzaje", 12.5, 800.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manualna 5-biegowa", 45.0, 2500.0, sprzeglo);
        Silnik silnik = new Silnik("1.9 TDI", 150.0, 5000.0);
        Pozycja start = new Pozycja(0, 0 );

        Samochod dylizans = new Samochod("KR 42067", "Seat Toledo", 230.0, silnik, skrzynia, start);

        dylizans.wlacz();

        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        silnik.zwiekszObroty();
        silnik.zwiekszObroty();
        System.out.println("Aktualna predkosc: " + dylizans.getAktPredkosc() + "km/h");

        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Aktualna predkosc: " + dylizans.getAktPredkosc() + "km/h");

        System.out.println("Calkowita waga czesci: " + dylizans.getWaga() + "kg");

        dylizans.jedzDo(new Pozycja(15.5, 30.0));
        System.out.println("Sprawdzenie pozycji: " +dylizans.getAktualnaPozycja().getPozycja());

        dylizans.wylacz();
        System.out.println("Bieg po wylaczeniu dylizansu rozpusty: " + skrzynia.getAktualnyBieg());
        System.out.println("Predkosc po wylaczeniu " + dylizans.getAktPredkosc());
    }
}
