
package eus.liburutegia.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class BilaketaController {

    @FXML private TextField txtTestua;
    @FXML private ComboBox<String> cmbGeneroa;
    @FXML private Slider sldUrtea;
    @FXML private Label lblUrtea;
    @FXML private RadioButton rbPaperean;
    @FXML private RadioButton rbDigitala;
    @FXML private CheckBox chkEskuragarri;
    @FXML private Button btnGarbitu;
    @FXML private Button btnBilatu;
    @FXML private Label lblMezua;
    @FXML private ToggleGroup formatua;

    @FXML
    public void initialize() {

        cmbGeneroa.getItems().addAll(
                "Guztiak",
                "Eleberria",
                "Poesia",
                "Antzerkia",
                "Saiakera"
        );

        cmbGeneroa.setValue("Guztiak");

        lblUrtea.setText(String.valueOf((int) sldUrtea.getValue()));

        sldUrtea.valueProperty().addListener((observable, zaharra, berria) -> {
            lblUrtea.setText(String.valueOf(berria.intValue()));
        });
    }

    @FXML
    private void bilatu() {

        String testua = txtTestua.getText();
        String generoa = cmbGeneroa.getValue();
        int urtea = (int) sldUrtea.getValue();

        String aukeratutakoFormatua = "Edozein";

        if (rbPaperean.isSelected()) {
            aukeratutakoFormatua = "Paperean";
        } else if (rbDigitala.isSelected()) {
            aukeratutakoFormatua = "Digitala";
        }

        boolean eskuragarri = chkEskuragarri.isSelected();

        lblMezua.setText(
                "Bilatzen: \"" + testua + "\" | " +
                        generoa + " | " +
                        urtea + "-tik | " +
                        aukeratutakoFormatua + " | " +
                        "Eskuragarri: " + eskuragarri
        );
    }

    @FXML
    private void garbitu() {

        txtTestua.clear();
        cmbGeneroa.setValue("Guztiak");
        sldUrtea.setValue(2000);
        rbPaperean.setSelected(true);
        chkEskuragarri.setSelected(false);

        lblMezua.setText("Bilatzen: ...");
    }
}
