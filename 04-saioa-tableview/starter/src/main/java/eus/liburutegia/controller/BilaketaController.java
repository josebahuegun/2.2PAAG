package eus.liburutegia.controller;

import eus.liburutegia.Pantaila;
import eus.liburutegia.SceneManager;
import eus.liburutegia.dao.LiburuDAO;
import eus.liburutegia.model.Liburua;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

public class BilaketaController {

    @FXML private TextField testuaField;
    @FXML private ComboBox<String> generoaCombo;
    @FXML private Slider urteaSlider;
    @FXML private Label urteaLabel;
    @FXML private ToggleGroup formatuaGroup;
    @FXML private CheckBox eskuragarriCheck;
    @FXML private Label mezuaLabel;

    @FXML private TableView<Liburua> liburuakTaula;
    @FXML private TableColumn<Liburua, String> izenburuaZutabea;
    @FXML private TableColumn<Liburua, String> egileaZutabea;
    @FXML private TableColumn<Liburua, Integer> urteaZutabea;
    @FXML private TableColumn<Liburua, String> generoaZutabea;
    @FXML private TableColumn<Liburua, String> formatuaZutabea;

    private final LiburuDAO liburuDAO = new LiburuDAO();

    @FXML
    private void initialize() {

        generoaCombo.getItems().addAll(
                "Guztiak", "Eleberria", "Poesia", "Saiakera", "Komikia"
        );

        generoaCombo.getSelectionModel().selectFirst();

        urteaLabel.setText(String.valueOf((int) urteaSlider.getValue()));

        urteaSlider.valueProperty().addListener((obs, zaharra, berria) ->
                urteaLabel.setText(String.valueOf(berria.intValue())));

        // Zutabeak Liburua klaseko atributuekin lotu.
        izenburuaZutabea.setCellValueFactory(
                new PropertyValueFactory<>("izenburua"));

        egileaZutabea.setCellValueFactory(
                new PropertyValueFactory<>("egilea"));

        urteaZutabea.setCellValueFactory(
                new PropertyValueFactory<>("urtea"));

        generoaZutabea.setCellValueFactory(
                new PropertyValueFactory<>("generoa"));

        formatuaZutabea.setCellValueFactory(
                new PropertyValueFactory<>("formatua"));

        // Datu-basetik liburu guztiak kargatu.
        kargatuLiburuak();
    }

    private void kargatuLiburuak() {
        try {
            liburuakTaula.setItems(
                    FXCollections.observableArrayList(liburuDAO.getAll())
            );

            mezuaLabel.setText(
                    liburuakTaula.getItems().size() + " liburu kargatu dira."
            );

        } catch (RuntimeException e) {
            mezuaLabel.setText("Errorea datu-basearekin: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void bilatu() {
        RadioButton formatua =
                (RadioButton) formatuaGroup.getSelectedToggle();

        try {
            var emaitzak = liburuDAO.bilatu(
                    testuaField.getText(),
                    generoaCombo.getValue(),
                    (int) urteaSlider.getValue(),
                    formatua.getText(),
                    eskuragarriCheck.isSelected()
            );

            liburuakTaula.setItems(
                    FXCollections.observableArrayList(emaitzak)
            );

            mezuaLabel.setText(
                    emaitzak.size() + " liburu aurkitu dira."
            );

        } catch (RuntimeException e) {
            mezuaLabel.setText("Errorea bilatzean: " + e.getMessage());
            e.printStackTrace();
        }
    }
    @FXML
    private void ezabatu() {

        // Taulan hautatutako liburua lortu
        Liburua liburua = liburuakTaula.getSelectionModel().getSelectedItem();

        // Libururik hautatu ez bada
        if (liburua == null) {
            mezuaLabel.setText("Ez duzu libururik hautatu.");
            return;
        }

        // Ezabatzeko baieztapena eskatu
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);

        alerta.setTitle("Liburua ezabatu");
        alerta.setHeaderText("Ziur zaude liburua ezabatu nahi duzula?");
        alerta.setContentText(liburua.getIzenburua());

        alerta.showAndWait().ifPresent(erantzuna -> {

            if (erantzuna == ButtonType.OK) {

                try {
                    // Datu-basetik ezabatu
                    liburuDAO.ezabatu(liburua.getId());

                    // Taulatik ezabatu, berriro kargatu gabe
                    liburuakTaula.getItems().remove(liburua);

                    mezuaLabel.setText("Liburua ezabatu da.");

                } catch (RuntimeException e) {
                    mezuaLabel.setText("Errorea ezabatzean: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
    }


    @FXML
    private void garbitu() {
        testuaField.clear();
        generoaCombo.getSelectionModel().selectFirst();
        urteaSlider.setValue(2000);
        formatuaGroup.selectToggle(formatuaGroup.getToggles().get(0));
        eskuragarriCheck.setSelected(false);
        mezuaLabel.setText("");

        kargatuLiburuak();
    }

    @FXML
    private void liburuBerria() {
        SceneManager.aldatu(Pantaila.FORMULARIOA);
    }

    public void erakutsiMezua(String mezua) {
        mezuaLabel.setText(mezua);
    }
}
