package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SilnikTest {

    @Test
    public void wlaczWylacz() {
        Silnik silnik = new Silnik("1.9TDI", 200, 3000);
        assertEquals(0, silnik.getObroty());

        silnik.uruchom();
        assertEquals(800, silnik.getObroty());

        silnik.zatrzymaj();
        assertEquals(0, silnik.getObroty());

    }

    @Test
    public void sprawdzanieObrotow(){

        Silnik silnik = new Silnik("1.9TDI", 200, 3000);
        assertEquals(0, silnik.getObroty());

        silnik.uruchom();
        silnik.zwiekszObroty();
        assertEquals(900, silnik.getObroty());
        silnik.zwiekszObroty();
        assertEquals(1000, silnik.getObroty());
        silnik.zmniejszObroty();
        assertEquals(900, silnik.getObroty());
        silnik.zmniejszObroty();
        assertEquals(800, silnik.getObroty());
        silnik.zmniejszObroty();
        assertEquals(800, silnik.getObroty());
        silnik.zatrzymaj();
        assertEquals(0, silnik.getObroty());


    }

}