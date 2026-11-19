package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    int aktualnyBieg;
    int iloscBiegow;
    double aktualnePrzelozenie;
    Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String nazwa, double waga, double cena) {
        super(nazwa, waga, cena);
        aktualnyBieg = 0;
        aktualizacjaPrzelozenia();
    }
    public void zwiekszBieg(){
        sprzeglo.wcisnij();
        if(aktualnyBieg > iloscBiegow){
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
        if(aktualnyBieg > 0 && sprzeglo.stanSprzegla == true){
            aktualnyBieg--;
            System.out.println("Bieg zmniejszony na: " + aktualnyBieg);

            aktualizacjaPrzelozenia();
        }
        else {
            System.out.println("Samochod jest na biegu jalowym (0). ");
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
        }
        System.out.println("    -> Nowe przelozenie: " + aktualnePrzelozenie);
    }
}
