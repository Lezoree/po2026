package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SkrzyniaBiegowTest {
    private static final double DELTA = 0.1;
    @org.junit.Test
    public void zwiekszanieBieguZeSprzeglem() {
        Sprzeglo sprzeglo = new Sprzeglo("Luk", 5.0, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual 5-biegowy", 40.0, 2500.0, sprzeglo);

        sprzeglo.wcisnij();

        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg(),DELTA);

        skrzynia.zwiekszBieg(); //2
        skrzynia.zwiekszBieg(); //3
        skrzynia.zwiekszBieg(); //4
        skrzynia.zwiekszBieg(); //5
        skrzynia.zwiekszBieg(); //6?

        assertEquals(5, skrzynia.getAktualnyBieg());
        assertEquals(2.0, skrzynia.getAktualnePrzelozenie(),DELTA);

    }
    @org.junit.Test
    public void zmniejszanieBieguZeSprzeglem(){
        Sprzeglo sprzeglo = new Sprzeglo("Luk", 5.0, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual 5-biegowy", 40.0, 2500.0, sprzeglo);

        sprzeglo.wcisnij();

        skrzynia.zmniejszBieg(); //-1?
        assertEquals(0, skrzynia.getAktualnyBieg());
        assertEquals(0.0, skrzynia.getAktualnePrzelozenie(), DELTA);

        skrzynia.zwiekszBieg();     //1
        skrzynia.zwiekszBieg();     //2
        skrzynia.zmniejszBieg();    //1

        assertEquals(1, skrzynia.getAktualnyBieg());
        assertEquals(1.12, skrzynia.getAktualnePrzelozenie(), DELTA);

    }

    @org.junit.Test(expected = IllegalStateException.class)
    public void zmniejszanieBieguBezSprzegla() {
        Sprzeglo sprzeglo = new Sprzeglo("Luk", 5.0, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual 5-biegowy", 40.0, 2500.0, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();

        skrzynia.zmniejszBieg();
    }

    @org.junit.Test(expected = IllegalStateException.class)
    public void zwiekszanieBieguBezSprzegla() {
        Sprzeglo sprzeglo = new Sprzeglo("Luk", 5.0, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual 5-biegowy", 40.0, 2500.0, sprzeglo);

        skrzynia.zwiekszBieg();
    }

    @org.junit.Test(expected = IllegalStateException.class)
    public void zmianaBieguBezStworzonegoSprzegla() {
        //Sprzeglo sprzeglo = new Sprzeglo("Luk", 5.0, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual 5-biegowy", 40.0, 2500.0, null);
        skrzynia.zwiekszBieg();
    }


}