package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class DodajSamochodController {

    @FXML
    private TextField modelTextField;
    @FXML
    private TextField rejestracjaTextField;
    @FXML
    private TextField predkoscMaxTextField;
    @FXML
    private ComboBox<RodzajSilnika> silnikComboBox;
    @FXML
    private Button zatwierdzButton;
    @FXML
    private Button anulujButton;

    private SamochodController mainController;

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Blad");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    public void initialize() {
        silnikComboBox.getItems().addAll(RodzajSilnika.values());
        silnikComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onZatwierdzButton() {
        String model = modelTextField.getText().trim();
        String rejestracja = rejestracjaTextField.getText().trim();
        String predkoscTekst = predkoscMaxTextField.getText().trim();

        if (model.isEmpty()) {
            pokazBlad("Podaj model samochodu.");
            return;
        }
        if (rejestracja.isEmpty()) {
            pokazBlad("Podaj rejestracje.");
            return;
        }
        if (mainController.czyIstniejeRejestracja(rejestracja)) {
            pokazBlad("Samochod o takim numerze rejestracyjnym juz istnieje.");
            return;
        }

        double predkoscMax;
        try {
            predkoscMax = Double.parseDouble(predkoscTekst);
            if (predkoscMax <= 0) {
                pokazBlad("Predkosc maksymalna musi byc niezerowa. ");
                return;
            }
        } catch (NumberFormatException e) {
            pokazBlad("Podaj poprawna wartosc dla predkosci maksymalnej");
            return;
        }

        Silnik silnik = silnikComboBox.getValue().utworz();
        Sprzeglo sprzeglo = new Sprzeglo("Sprzeglo LUK", 12.5, 800.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manualna 5-biegowa", 45.0, 2500.0, sprzeglo);
        Pozycja start = new Pozycja(0, 0);

        Samochod nowy = new Samochod(rejestracja, model, predkoscMax, silnik, skrzynia, start);
        mainController.dodajSamochod(nowy);
        ((Stage) zatwierdzButton.getScene().getWindow()).close();
    }

    @FXML
    private void onAnulujButton() {
        ((Stage) anulujButton.getScene().getWindow()).close();
    }




}
