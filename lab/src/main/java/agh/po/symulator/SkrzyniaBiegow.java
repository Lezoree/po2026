package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    private int aktualnyBieg;
    private final int iloscBiegow = 5;
    private double aktualnePrzelozenie;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String nazwa, double waga, double cena, Sprzeglo sprzeglo) {
        super(nazwa, waga, cena);
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0;
        aktualizacjaPrzelozenia();
    }
    public void zwiekszBieg(){
        sprzeglo.wcisnij();
        if(aktualnyBieg < iloscBiegow && sprzeglo.isStanSprzegla()){
            aktualnyBieg++;
            System.out.println("Bieg zwiekszony na: " + aktualnyBieg);

            aktualizacjaPrzelozenia();
        }
        else {
            System.out.println("Osiagnieto maksymalny bieg: " + iloscBiegow);
        }
        sprzeglo.zwolnij();
    }

    public void zmniejszBieg(){
        sprzeglo.wcisnij();
        if(aktualnyBieg > 0 && sprzeglo.isStanSprzegla()){
            aktualnyBieg--;
            System.out.println("Bieg zmniejszony na: " + aktualnyBieg);

            aktualizacjaPrzelozenia();
        }
        else {
            System.out.println("Samochod jest na biegu jalowym. ");
        }
        sprzeglo.zwolnij();
    }

    public void aktualizacjaPrzelozenia(){
        switch (aktualnyBieg){
            case 0:
                aktualnePrzelozenie = 0;
                break;
            case 1:
                aktualnePrzelozenie = 1.12;
                break;
            case 2:
                aktualnePrzelozenie = 1.2;
                break;
            case 3:
                aktualnePrzelozenie = 1.4;
                break;
            case 4:
                aktualnePrzelozenie = 1.75;
                break;
            case 5:
                aktualnePrzelozenie = 2.0;
                break;
        }
        System.out.println("    -> Nowe przelozenie: " + aktualnePrzelozenie);
    }

    public double getAktualnePrzelozenie(){
        return aktualnePrzelozenie;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    public int getAktualnyBieg(){
        return aktualnyBieg;
    }
}
