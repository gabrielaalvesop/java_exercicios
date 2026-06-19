package olamundojavafx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class OlaMundoController {

    @FXML
    private Label mensagemLabel;

    @FXML
    private void mostrarMensagem() {
        mensagemLabel.setText("Ol\u00E1, Mundo!");
    }
}
