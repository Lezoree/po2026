package agh.po.symulatorgui;

import agh.po.symulator.*;
import agh.po.symulator.Samochod;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class SamochodController {

    public TextField modelTextField;
    public TextField rejestracjaTextField;
    public TextField wagaSamochoduTextField;
    public TextField predkoscTextField;
    public Button wlaczButton;
    public Button wylaczButton;


    public TextField nazwaSkrzyniTextField;
    public TextField cenaSkrzyniTextField;
    public TextField wagaSkrzyniTextField;
    public TextField biegTextField;
    public Button zwiekszBiegButton;
    public Button zmniejszBiegButton;


    public TextField nazwaSilnikaTextField;
    public TextField cenaSilnikaTextField;
    public TextField wagaSilnikaTextField;
    public TextField obrotyTextField;
    public Button dodajGazuButton;
    public Button zdejmijGazuButton;


    public TextField nazwaSprzeglaTextField;
    public TextField cenaSprzeglaTextField;
    public TextField wagaSprzeglaTextField;
    public TextField stanSprzeglaTextField;
    public Button nacisnijSprzegloButton;
    public Button zwolnijSprzegloButton;
    
    public ComboBox carComboBox;
    public Button dodajNowyButton;
    public Button usunButton;

    Sprzeglo sprzeglo = new Sprzeglo("Sprzeglo LUK", 12.5, 800.0);
    SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manualna 5-biegowa", 45.0, 2500.0, sprzeglo);
    Silnik silnik = new Silnik("1.9 TDI", 150.0, 5000.0);
    Pozycja start = new Pozycja(0, 0 );

    Samochod samochod = new Samochod("KR 9042S", "Seat Toledo", 230.0, silnik, skrzynia, start);

    @FXML
    private void onWlaczButton() {
        samochod.wlacz();
        refresh();
    }
    @FXML
    private void onWylaczButton() {
        samochod.wylacz();
        refresh();
    }
    @FXML
    private void onZwiekszBiegButton() {
        skrzynia.zwiekszBieg();
        refresh();
    }
    @FXML
    private void onZmniejszBiegButton() {
        skrzynia.zmniejszBieg();
        refresh();
    }
    @FXML
    private void onDodajGazuButton() {
        silnik.zwiekszObroty();
        refresh();
    }
    @FXML
    private void onZdejmijGazuButton() {
        silnik.zmniejszObroty();
        refresh();
    }
    @FXML
    private void onNacisnijSprzegloButton() {
        sprzeglo.wcisnij();
        refresh();
    }
    @FXML
    private void onZwolnijSprzegloButton() {
        sprzeglo.zwolnij();
        refresh();
    }

    private void refresh() {
        modelTextField.setText(samochod.getModel());
        rejestracjaTextField.setText(samochod.getNrRejest());
        wagaSamochoduTextField.setText(samochod.getWagaTekst());
        predkoscTextField.setText(samochod.getAktPredkoscTekst());
        nazwaSkrzyniTextField.setText(skrzynia.getNazwa());
        cenaSkrzyniTextField.setText(samochod.getCenaSkrzyniTekst());

    }



}
