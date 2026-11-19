package agh.po.symulator;

public class Silnik extends Komponent{
    public final float maxObroty = 5000;
    public float obroty;

    public Silnik(String nazwa, double waga, double cena){
        super(nazwa, waga, cena);
        obroty = 0;
    }
    public void uruchom() {
        obroty = 800;
        System.out.println("Silnik uruchomiony.");
        System.out.println("Obroty = " +  obroty);
    }

    public void zatrzymaj() {
        obroty = 0;
        System.out.println("Silnik zatrzymany." + obroty);
        System.out.println("Obroty = " +  obroty);
    }

    public void zwiekszOborty() {
        obroty = obroty + 100;
        if (obroty > maxObroty) obroty = maxObroty;
        System.out.println("Obroty = " +  obroty);
    }

    public void zmniejszObroty() {
        obroty = obroty - 100;
        if (obroty < 800) obroty = 800;
        System.out.println("Obroty = " +  obroty);
    }
}
