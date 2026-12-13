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

        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        assertEquals(1, skrzynia.getAktualnyBieg(),DELTA);

        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } //2
        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } //3
        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } //4
        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } //5
        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } //6?

        assertEquals(5, skrzynia.getAktualnyBieg());
        assertEquals(2.0, skrzynia.getAktualnePrzelozenie(),DELTA);

    }
    @org.junit.Test
    public void zmniejszanieBieguZeSprzeglem(){
        Sprzeglo sprzeglo = new Sprzeglo("Luk", 5.0, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual 5-biegowy", 40.0, 2500.0, sprzeglo);

        sprzeglo.wcisnij();

        try {
            skrzynia.zmniejszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } //-1?
        assertEquals(0, skrzynia.getAktualnyBieg());
        assertEquals(0.0, skrzynia.getAktualnePrzelozenie(), DELTA);

        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }     //1
        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }     //2
        try {
            skrzynia.zmniejszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }    //1

        assertEquals(1, skrzynia.getAktualnyBieg());
        assertEquals(1.12, skrzynia.getAktualnePrzelozenie(), DELTA);

    }

    @org.junit.Test(expected = Exception.class)
    public void zmniejszanieBieguBezSprzegla() throws Exception{
        Sprzeglo sprzeglo = new Sprzeglo("Luk", 5.0, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual 5-biegowy", 40.0, 2500.0, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();

        skrzynia.zmniejszBieg();
    }

    @org.junit.Test(expected = Exception.class)
    public void zwiekszanieBieguBezSprzegla() throws Exception{
        Sprzeglo sprzeglo = new Sprzeglo("Luk", 5.0, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual 5-biegowy", 40.0, 2500.0, sprzeglo);

        skrzynia.zwiekszBieg();
    }

    @org.junit.Test(expected = Exception.class)
    public void zmianaBieguBezStworzonegoSprzegla() throws Exception{
        //Sprzeglo sprzeglo = new Sprzeglo("Luk", 5.0, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual 5-biegowy", 40.0, 2500.0, null);
        skrzynia.zwiekszBieg();
    }


}