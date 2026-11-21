package agh.po.symulator;

public class Silnik extends Komponent{
    private final int maxObroty = 5000;
    public int   obroty;
    private boolean isUruchomiony;

    public Silnik(String nazwa, double waga, double cena){
        super(nazwa, waga, cena);
        this.obroty = 0;
        this.isUruchomiony = false;
    }
    public void uruchom() {
        this.isUruchomiony = true;
        obroty = 800;
        System.out.println("Silnik uruchomiony.");
        System.out.println("Obroty = " +  obroty);
    }

    public void zatrzymaj() {
        this.isUruchomiony = false;
        obroty = 0;
        System.out.println("Silnik zatrzymany." + obroty);
        System.out.println("Obroty = " +  obroty);
    }

    public void zwiekszObroty() {
        if(isUruchomiony) {
        obroty = obroty + 100;
        if (obroty > maxObroty) obroty = maxObroty;
        System.out.println("Obroty = " +  obroty);
        }
        else {
            System.out.println("Silnik nie pracuje. Nie można zwiększyć obrotów.");
        }
    }

    public void zmniejszObroty() {
        if(isUruchomiony) {
            obroty = obroty - 100;
            if (obroty < 800) obroty = 800;
            System.out.println("Obroty = " + obroty);
        }
        else {
            System.out.println("Silnik jest wyłączony.");
        }
        }

    public int getMaxObroty(){
        return maxObroty;
    }

    public int getObroty(){
        return obroty;
    }
}
