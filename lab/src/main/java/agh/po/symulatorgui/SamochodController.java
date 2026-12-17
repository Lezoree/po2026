package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.Alert;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.application.Platform;

public class SamochodController implements SamochodListener{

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
    
    public ComboBox<Samochod> carComboBox;
    public Button dodajNowyButton;
    public Button usunButton;

    public AnchorPane mapPane;
    public ImageView carImageView;
    public Button jedzDoCeluButton;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    public void initialize() {
        Sprzeglo sprzeglo1 = new Sprzeglo("Sprzeglo LUK", 12.5, 800.0);
        SkrzyniaBiegow skrzynia1 = new SkrzyniaBiegow("Manualna 5-biegowa", 45.0, 2500.0, sprzeglo1);
        Silnik silnik1 = new Silnik("1.9 TDI", 150.0, 5000.0);
        Pozycja start1 = new Pozycja(0, 0);
        samochody.add(new Samochod("KR 9042S", "Seat Toledo", 230.0, silnik1, skrzynia1, start1));

        Sprzeglo sprzeglo2 = new Sprzeglo("Sprzeglo Sachs", 14.0, 900.0);
        SkrzyniaBiegow skrzynia2 = new SkrzyniaBiegow("Manualna 5-biegowa", 50.0, 3200.0, sprzeglo2);
        Silnik silnik2 = new Silnik("2.0 TSI", 180.0, 7500.0);
        Pozycja start2 = new Pozycja(50, 50);
        samochody.add(new Samochod("KR 2137A", "Audi A3", 240.0, silnik2, skrzynia2, start2));

        carComboBox.setItems(samochody);
        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());

        mapPane.setOnMouseClicked(event -> {
            if (samochod == null) return;
            Pozycja cel = new Pozycja(event.getX(), event.getY());
            samochod.jedzDo(cel);
        });

    }

    @FXML
    private void onWlaczButton() {
        if (samochod == null) return;
        samochod.wlacz();
    }
    @FXML
    private void onWylaczButton() {
        if (samochod == null) return;
        samochod.wylacz();
    }
    @FXML
    private void onZwiekszBiegButton() {
        if (samochod == null) return;
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }
    @FXML
    private void onZmniejszBiegButton() {
        if (samochod == null) return;
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }
    @FXML
    private void onDodajGazuButton() {
        if (samochod == null) return;
        samochod.zwiekszObroty();
    }
    @FXML
    private void onZdejmijGazuButton() {
        if (samochod == null) return;
        samochod.zmniejszObroty();
    }
    @FXML
    private void onNacisnijSprzegloButton() {
        if (samochod == null) return;
        samochod.wcisnijSprzeglo();
    }
    @FXML
    private void onZwolnijSprzegloButton() {
        if (samochod == null) return;
        samochod.zwolnijSprzeglo();
    }

    private void refresh() {
        if (samochod == null) return;

        Silnik aktSilnik = samochod.getSilnik();
        SkrzyniaBiegow aktSkrzynia = samochod.getSkrzynia();
        Sprzeglo aktSprzeglo = aktSkrzynia.getSprzeglo();

        modelTextField.setText(samochod.getModel());
        rejestracjaTextField.setText(samochod.getNrRejest());
        wagaSamochoduTextField.setText(samochod.getWagaTekst());
        predkoscTextField.setText(samochod.getAktPredkoscTekst());

        nazwaSkrzyniTextField.setText(aktSkrzynia.getNazwa());
        cenaSkrzyniTextField.setText(samochod.getCenaSkrzyniTekst());
        wagaSkrzyniTextField.setText(samochod.getWagaSkrzyniTekst());
        biegTextField.setText(aktSkrzynia.getAktualnyBiegTekst());

        nazwaSilnikaTextField.setText(aktSilnik.getNazwa());
        cenaSilnikaTextField.setText(String.valueOf(aktSilnik.getCena()));
        wagaSilnikaTextField.setText(String.valueOf(aktSilnik.getWaga()));
        obrotyTextField.setText(String.valueOf(aktSilnik.getObroty()));

        nazwaSprzeglaTextField.setText(aktSprzeglo.getNazwa());
        cenaSprzeglaTextField.setText(String.valueOf(aktSprzeglo.getCena()));
        wagaSprzeglaTextField.setText(String.valueOf(aktSprzeglo.getWaga()));
        stanSprzeglaTextField.setText(String.valueOf(aktSprzeglo.isStanSprzegla()));

        carImageView.setTranslateX(samochod.getAktualnaPozycja().getX());
        carImageView.setTranslateY(samochod.getAktualnaPozycja().getY());
    }

    @FXML
    public void onJedzDoCeluButton() {
        if (samochod == null) return;
        samochod.jedzDo(new Pozycja(300, 200));
    }

    private void wyczyscPola() {
        modelTextField.setText("");
        rejestracjaTextField.setText("");
        wagaSamochoduTextField.setText("");
        predkoscTextField.setText("");

        nazwaSkrzyniTextField.setText("");
        cenaSkrzyniTextField.setText("");
        wagaSkrzyniTextField.setText("");
        biegTextField.setText("");

        nazwaSilnikaTextField.setText("");
        cenaSilnikaTextField.setText("");
        wagaSilnikaTextField.setText("");
        obrotyTextField.setText("");

        nazwaSprzeglaTextField.setText("");
        cenaSprzeglaTextField.setText("");
        wagaSprzeglaTextField.setText("");
        stanSprzeglaTextField.setText("");

    }

    @FXML
    public void onUsunButton() {
        Samochod wybrany = carComboBox.getSelectionModel().getSelectedItem();
        if (wybrany == null) {
            wybrany = samochod;
        }
        if (wybrany == null) return;

        samochody.remove(wybrany);

        if (samochody.isEmpty()) {
            carComboBox.getSelectionModel().clearSelection();
            ustawAktywny(null);
        } else {
            carComboBox.getSelectionModel().selectFirst();
            ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
        }
    }

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }

    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }
}
