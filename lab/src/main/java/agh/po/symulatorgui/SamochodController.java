package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class SamochodController implements SamochodListener{

    @FXML private TextField modelTextField;
    @FXML private TextField rejestracjaTextField;
    @FXML private TextField wagaSamochoduTextField;
    @FXML private TextField predkoscTextField;
    @FXML private Button wlaczButton;
    @FXML private Button wylaczButton;


    @FXML private TextField nazwaSkrzyniTextField;
    @FXML private TextField cenaSkrzyniTextField;
    @FXML private TextField wagaSkrzyniTextField;
    @FXML private TextField biegTextField;
    @FXML private Button zwiekszBiegButton;
    @FXML private Button zmniejszBiegButton;


    @FXML private TextField nazwaSilnikaTextField;
    @FXML private TextField cenaSilnikaTextField;
    @FXML private TextField wagaSilnikaTextField;
    @FXML private TextField obrotyTextField;
    @FXML private Button dodajGazuButton;
    @FXML private Button zdejmijGazuButton;


    @FXML private TextField nazwaSprzeglaTextField;
    @FXML private TextField cenaSprzeglaTextField;
    @FXML private TextField wagaSprzeglaTextField;
    @FXML private TextField stanSprzeglaTextField;
    @FXML private Button nacisnijSprzegloButton;
    @FXML private Button zwolnijSprzegloButton;

    @FXML private ComboBox<Samochod> samochodComboBox;
    @FXML private Button dodajNowyButton;
    @FXML private Button usunButton;

    @FXML private AnchorPane mapaPane;
    @FXML private ImageView samochodImageView;
    @FXML private Button jedzDoCeluButton;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Blad");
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

        samochodComboBox.setItems(samochody);
        samochodComboBox.setOnAction(event ->
                ustawAktywny(samochodComboBox.getSelectionModel().getSelectedItem()));
        samochodComboBox.getSelectionModel().selectFirst();
        ustawAktywny(samochodComboBox.getSelectionModel().getSelectedItem());

        mapaPane.setOnMouseClicked(event -> {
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

        samochodImageView.setTranslateX(samochod.getAktualnaPozycja().getX());
        samochodImageView.setTranslateY(samochod.getAktualnaPozycja().getY());
    }

    @FXML
    private void onJedzDoCeluButton() {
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
    private void onUsunButton() {
        Samochod wybrany = samochodComboBox.getSelectionModel().getSelectedItem();
        if (wybrany == null) {
            wybrany = samochod;
        }
        if (wybrany == null) return;

        samochody.remove(wybrany);

        if (samochody.isEmpty()) {
            samochodComboBox.getSelectionModel().clearSelection();
            ustawAktywny(null);
            wyczyscPola();
        } else {
            samochodComboBox.getSelectionModel().selectFirst();
            ustawAktywny(samochodComboBox.getSelectionModel().getSelectedItem());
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

    public boolean czyIstniejeRejestracja(String nrRejest) {
        for (Samochod s : samochody) {
            if (s.getNrRejest().equalsIgnoreCase(nrRejest)) {
                return true;
            }
        }
        return false;
    }

    @FXML
    private void onDodajNowyButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    public void dodajSamochod(Samochod nowy) {
        samochody.add(nowy);
        samochodComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }
}
