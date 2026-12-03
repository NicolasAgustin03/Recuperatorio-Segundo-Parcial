/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import excepciones.DatoInvalidoException;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import modelo.Atraccion;
import modelo.Fabricante;
import modelo.Mecanica;
import modelo.Acuatica;



public class FormularioControlador {

    @FXML
    private TextField txtId;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtCapacidadMaxima;
    @FXML
    private TextField txtCostoMantenimientoMensual;
    @FXML
    private TextField txtAñoInstalacion;
    @FXML
    private TextField txtIdFabricante;
    @FXML
    private Label lblFabricante;
    @FXML
    private TextField txtTipo;
    @FXML
    private TextField txtVelocidadMaxima;
    @FXML
    private TextField txtProfundidadMaxima;
    @FXML
    private Button btnAceptar;
    @FXML
    private Button btnCancelar;

    private List<Fabricante> fabricantes;
    private Atraccion resultado;
    private boolean confirmado;

    
    public void setFabricantes(List<Fabricante> fabricantes) {
        this.fabricantes = fabricantes;

        StringBuilder sb = new StringBuilder("Fabricantes activos (escribí el ID):");

        for (Fabricante f : fabricantes) {
            sb.append(System.lineSeparator()).append(f.getId()).append(" - ").append(f);
        }
        this.lblFabricante.setText(sb.toString());
    }

    
    public void setAtraccion(Atraccion atraccion) {
        if (atraccion == null) {
            return;
        }

        this.txtId.setText(String.valueOf(atraccion.getIdAtraccion()));
        this.txtId.setDisable(true);   

        this.txtNombre.setText(atraccion.getNombre());
        this.txtCapacidadMaxima.setText(String.valueOf(atraccion.getCapacidadMaxima()));
        this.txtCostoMantenimientoMensual.setText(String.valueOf(atraccion.getCostoMantenimientoMensual()));
        this.txtIdFabricante.setText(String.valueOf(atraccion.getFabricante().getId()));

        if (atraccion instanceof Mecanica) {
            this.txtTipo.setText("mecanica");
            this.txtVelocidadMaxima.setText(String.valueOf(((Mecanica) atraccion).getVelocidadMaxima()));
        } else {
            this.txtTipo.setText("acuatica");
            this.txtProfundidadMaxima.setText(String.valueOf(((Acuatica) atraccion).getProfundidadMaxima()));
        }
    }

    public Atraccion getAtraccion() {
        return resultado;
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    @FXML
    private void aceptar() {
        try {
            int id = Integer.parseInt(this.txtId.getText());
            String nombre = this.txtNombre.getText();
            int capacidadMaxima = Integer.parseInt(this.txtCapacidadMaxima.getText());
            int costoMantenimientoMensual = Integer.parseInt(this.txtCostoMantenimientoMensual.getText());
            int añoInstalacion = Integer.parseInt(this.txtAñoInstalacion.getText());
            Fabricante fabricante = this.buscarFabricante(Integer.parseInt(this.txtIdFabricante.getText()));
            String tipo = this.txtTipo.getText();

            
            Atraccion nuevo;

            if (tipo.equalsIgnoreCase("mecanica")) {
                int velocidadMaxima = Integer.parseInt(this.txtVelocidadMaxima.getText());
                nuevo = new Mecanica(id, nombre, capacidadMaxima, costoMantenimientoMensual, añoInstalacion, fabricante, velocidadMaxima);
            } else if (tipo.equalsIgnoreCase("acuatica")) {
                nuevo = new Acuatica(id, nombre, capacidadMaxima, costoMantenimientoMensual, añoInstalacion, fabricante, Integer.parseInt(this.txtProfundidadMaxima.getText()));
            } else {
                throw new DatoInvalidoException("El tipo debe ser mecanica o acuatica.");
            }

            this.resultado = nuevo;
            this.confirmado = true;
            this.cerrarVentana();

        } catch (NumberFormatException e) {
            this.mostrarError("El id, la capacidad maxima, el año de instalacion , el costo de mantenimiento mensual, el id del fabricante , la velocidad maxima y la profundidad maxima "
                    + "deben ser números enteros.");
        } catch (DatoInvalidoException e) {
            this.mostrarError(e.getMessage());
        }
        
    }

    
    private Fabricante buscarFabricante(int id) throws DatoInvalidoException {
        for (Fabricante f : this.fabricantes) {
            if (f.getId() == id) {
                return f;
            }
        }
        throw new DatoInvalidoException("No existe un fabricante con ese id " + id + ".");
    }

    @FXML
    private void cancelar() {
        this.confirmado = false;
        this.cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) this.btnAceptar.getScene().getWindow();
        stage.close();
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Dato inválido");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
