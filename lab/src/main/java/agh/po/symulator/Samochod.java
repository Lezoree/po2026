package agh.po.symulator;

public class Samochod {
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja aktualnaPozycja;

    public Samochod(String nrRejest, String model, double predkoscMax, Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja aktualnaPozycja){
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;
        this.stanWlaczenia = false;
    }

    public void wlacz() {
        stanWlaczenia = true;
        System.out.println("Uruchamianie samochodu " + model + ", "+ nrRejest);
        silnik.uruchom();
    }
    public void wylacz() {
        stanWlaczenia = false;
        System.out.println(("Wylaczanie samochodu."));
        silnik.zatrzymaj();
        while(skrzynia.getAktualnyBieg() > 0){
            try {
                skrzynia.zmniejszBieg();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void jedzDo(Pozycja cel) {
        if(stanWlaczenia) {
            double deltaX = cel.getX() - aktualnaPozycja.getX();
            double deltaY = cel.getY() - aktualnaPozycja.getY();
            aktualnaPozycja.aktualizujPozycje(deltaX, deltaY);
            System.out.println("Samochod pojechal do: " + aktualnaPozycja.getPozycja());
        }
        else {
            System.out.println("Nie udalo sie przemiescic - samochod jesy wylaczony.");
        }
    }

    public double getWaga(){
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    public double getAktPredkosc(){
        if(!stanWlaczenia) {
            return 0;
        }
        double predkosc = silnik.getObroty() * skrzynia.getAktualnePrzelozenie() * 0.02;
        if (predkosc > predkoscMax){
            return predkoscMax;
        }
        return predkosc;
    }

    public Pozycja getAktualnaPozycja() {
        return aktualnaPozycja;
    }

    public String getModel() {
        return model;
    }

    public String getNrRejest() {
        return nrRejest;
    }

    public String getWagaTekst() {
        return String.valueOf(getWaga());
    }

    public String getAktPredkoscTekst() {
        return String.valueOf(getAktPredkosc());
    }

    public String getCenaSkrzyniTekst() {
        return String.valueOf(skrzynia.getCena());
    }

    public String getWagaSkrzyniTekst() {return String.valueOf(skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga());}

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }

}
