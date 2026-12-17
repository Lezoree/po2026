package agh.po.symulator;
import java.util.*;

public class Samochod extends Thread{
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja aktualnaPozycja;

    private final List<SamochodListener> listeners = new ArrayList<>();
    private volatile Pozycja cel;

    public Samochod(String nrRejest, String model, double predkoscMax, Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja aktualnaPozycja){
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;
        this.stanWlaczenia = false;
        setDaemon(true);
        start();
    }

    public void wlacz() {
        stanWlaczenia = true;
        System.out.println("Uruchamianie samochodu " + model + ", "+ nrRejest);
        silnik.uruchom();
        notifyListeners();
    }
    public void wylacz() {
        stanWlaczenia = false;
        System.out.println(("Wylaczanie samochodu."));
        silnik.zatrzymaj();
        Sprzeglo sprzeglo = skrzynia.getSprzeglo();
        boolean byloWcisniete = sprzeglo != null && sprzeglo.isStanSprzegla();
        if (sprzeglo != null && !byloWcisniete) {
            sprzeglo.wcisnij();
        }
        while(skrzynia.getAktualnyBieg() > 0){
            try {
                skrzynia.zmniejszBieg();
            } catch (Exception e) {
                System.out.println(e.getMessage());
                break;
            }
        }
        if (sprzeglo != null && !byloWcisniete) {
            sprzeglo.zwolnij();
        }
        notifyListeners();
    }

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    public double getWaga(){
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    public double getAktPredkosc(){
        if(!stanWlaczenia || (skrzynia.getSprzeglo() != null && skrzynia.getSprzeglo().isStanSprzegla())) {
            return 0;
        }
        double predkosc = silnik.getObroty() * skrzynia.getAktualnePrzelozenie() * 0.02;
        if (predkosc > predkoscMax){
            return predkoscMax;
        }
        return predkosc;
    }

    public void addListener(SamochodListener l) { listeners.add(l); }
    public void removeListener(SamochodListener l) { listeners.remove(l); }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public void zwiekszBieg() throws Exception {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty() {
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void zmniejszObroty() {
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }

    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !aktualnaPozycja.rowna(docelowa)) {
                aktualnaPozycja.przemiesc(dt, getAktPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }

        }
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
