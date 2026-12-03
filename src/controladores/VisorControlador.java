/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class VisorControlador {

    @FXML
    private ListView<String> listViewContenido;
    @FXML
    private Button btnCerrar;

    
    public void setContenido(List<String> lineas) {
        this.listViewContenido.getItems().setAll(lineas);
    }

    @FXML
    private void cerrar() {
        Stage stage = (Stage) this.btnCerrar.getScene().getWindow();
        stage.close();
    }
}
