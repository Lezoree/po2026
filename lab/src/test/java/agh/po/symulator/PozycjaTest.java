package agh.po.symulator;

import static org.junit.Assert.*;

public class PozycjaTest {

    private static final double DELTA = 0.1;   //tolerancja bledu

    @org.junit.Test
    public void przemiescDodatnie() {

        Pozycja pozycja = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(3.0, 4.0);       //trojkat 3,4,5

        pozycja.przemiesc(1.0, 2.5, cel);
        assertEquals(1.5, pozycja.getX(), DELTA);
        assertEquals(2.0, pozycja.getY(), DELTA);

        pozycja.przemiesc(2.0, 10.0, cel);
        assertEquals(3.0, pozycja.getX(), DELTA);
        assertEquals(4.0, pozycja.getY(), DELTA);

    }

    @org.junit.Test
    public void przemiescUjemne() {
        Pozycja pozycja = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(-3.0, -4.0);

        pozycja.przemiesc(1.0, 2.5, cel);
        assertEquals(-1.5, pozycja.getX(), DELTA);
        assertEquals(-2.0, pozycja.getY(), DELTA);

        pozycja.przemiesc(-1.0, 5.0, cel);      //ujemny czas pownien nic nie robic
        pozycja.przemiesc(1.0, -5.0, cel);      //ujemna predkosc tak samo
        assertEquals(-1.5, pozycja.getX(), DELTA);
        assertEquals(-2.0, pozycja.getY(), DELTA);
    }

    @org.junit.Test
    public void przemiescZeroNull() {
        Pozycja pozycja = new Pozycja(5.0, 5.0);
        Pozycja cel = new Pozycja(10.0, 10.0);

        pozycja.przemiesc(0.0, 10.0, cel);
        pozycja.przemiesc(5.0, 0.0, cel);
        pozycja.przemiesc(5.0, 10.0, new Pozycja(5.0, 5.0));
        pozycja.przemiesc(5.0, 10.0, null);

        assertEquals(5.0, pozycja.getX(), DELTA);
        assertEquals(5.0, pozycja.getY(), DELTA);
    }



}