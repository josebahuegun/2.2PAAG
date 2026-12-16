
package eus.liburutegia.controller;

import eus.liburutegia.Pantaila;
import eus.liburutegia.SceneManager;
import eus.liburutegia.dao.LiburuDAO;
import eus.liburutegia.model.Liburua;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class LiburuFormController {

    @FXML private TextField izenburuaField;
    @FXML private TextField egileaField;
    @FXML private TextField urteaField;
    @FXML private Label mezuaLabel;

    @FXML private ComboBox<String> generoaCombo;
    @FXML private ToggleGroup formatuaGroup;
    @FXML private RadioButton papereanRadio;
    @FXML private RadioButton digitalaRadio;
    @FXML private CheckBox eskuragarriCheck;

    private final LiburuDAO liburuDAO = new LiburuDAO();

    @FXML
    private void initialize() {
        mezuaLabel.setText("Bete datuak eta sakatu Gorde.");

        generoaCombo.getItems().addAll(
                "Eleberria", "Poesia", "Saiakera", "Komikia"
        );

        generoaCombo.getSelectionModel().selectFirst();
    }

    @FXML
    private void gorde() {

        String izenburua = izenburuaField.getText().trim();
        String egilea = egileaField.getText().trim();
        String urteaTestua = urteaField.getText().trim();

        // Izenburua eta egilea derrigorrezkoak dira.
        if (izenburua.isEmpty() || egilea.isEmpty()) {
            mezuaLabel.setText(
                    "Errorea: izenburua eta egilea bete behar dira."
            );
            return;
        }

        // Urtea zenbaki bihurtu.
        int urtea;

        try {
            urtea = Integer.parseInt(urteaTestua);

            if (urtea < 0) {
                mezuaLabel.setText("Errorea: urtea ezin da negatiboa izan.");
                return;
            }

        } catch (NumberFormatException e) {
            mezuaLabel.setText("Errorea: urteak zenbaki bat izan behar du.");
            return;
        }

        // Generoa eta formatua irakurri.
        String generoa = generoaCombo.getValue();

        RadioButton formatuaAukeratua =
                (RadioButton) formatuaGroup.getSelectedToggle();

        if (formatuaAukeratua == null || generoa == null) {
            mezuaLabel.setText("Errorea: aukeratu generoa eta formatua.");
            return;
        }

        String formatua = formatuaAukeratua.getText();

        boolean eskuragarri = eskuragarriCheck.isSelected();

        // Liburua sortu sei datuekin.
        Liburua liburua = new Liburua(
                izenburua,
                egilea,
                urtea,
                generoa,
                formatua,
                eskuragarri
        );

        // Datu-basean gorde.
        try {
            liburuDAO.gehitu(liburua);

            // Bilaketara itzuli.
            BilaketaController bilaketa =
                    SceneManager.aldatu(Pantaila.BILAKETA);

            bilaketa.erakutsiMezua(
                    "Gordeta: " + izenburua
                            + " (" + egilea + ", " + urtea + ")"
            );

        } catch (RuntimeException e) {
            mezuaLabel.setText("Errorea gordetzean: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void atzera() {
        SceneManager.aldatu(Pantaila.BILAKETA);
    }
}
