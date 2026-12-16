package eus.liburutegia.controller;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import java.io.IOException;
import eus.liburutegia.SceneManager;
import eus.liburutegia.Pantaila;

public class BilaketaController {

    @FXML private TextField testuaField;
    @FXML private ComboBox<String> generoaCombo;
    @FXML private Slider urteaSlider;
    @FXML private Label urteaLabel;
    @FXML private ToggleGroup formatuaGroup;
    @FXML private CheckBox eskuragarriCheck;
    @FXML private Label mezuaLabel;

    /**
     * FXMLan egin ezin dena: zerrendak bete eta propietateen aldaketak entzun.
     */
    @FXML
    private void initialize() {
        generoaCombo.getItems().addAll("Guztiak", "Eleberria", "Poesia", "Saiakera", "Komikia");
        generoaCombo.getSelectionModel().selectFirst();

        // Slider-ak ez du "onValueChange" atributurik: listener bat behar da.
        urteaLabel.setText(String.valueOf((int) urteaSlider.getValue()));
        urteaSlider.valueProperty().addListener((obs, zaharra, berria) ->
                urteaLabel.setText(String.valueOf(berria.intValue())));
    }

    @FXML
    private void liburuBerria() throws IOException {
        SceneManager.aldatu(Pantaila.LIBURU_FORM);
    }

    /** "Bilatu" botoia eta testu-eremuan Enter sakatzea. */
    @FXML
    private void bilatu() {
        RadioButton formatua = (RadioButton) formatuaGroup.getSelectedToggle();

        String mezua = "Bilatzen: \"" + testuaField.getText() + "\""
                + " | " + generoaCombo.getValue()
                + " | " + (int) urteaSlider.getValue() + "-tik aurrera"
                + " | " + formatua.getText()
                + (eskuragarriCheck.isSelected() ? " | eskuragarriak" : "");
        mezuaLabel.setText(mezua);
    }

    public void erakutsiGordeta(String izenburua) {
        mezuaLabel.setText("Gordeta: " + izenburua);
    }
    /** "Garbitu" botoia: hasierako egoerara itzuli. */
    @FXML
    private void garbitu() {
        testuaField.clear();
        generoaCombo.getSelectionModel().selectFirst();
        urteaSlider.setValue(2000);
        formatuaGroup.selectToggle(formatuaGroup.getToggles().get(0));
        eskuragarriCheck.setSelected(false);
        mezuaLabel.setText("");
    }
}
