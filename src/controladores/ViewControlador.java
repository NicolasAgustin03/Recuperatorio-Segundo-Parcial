/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import interfaces.Lector;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import modelo.Atraccion;
import modelo.Fabricante;
import modelo.GestorAtracciones;
import persistencia.GestorBinario;
import persistencia.GestorJSON;
import persistencia.ReporteTxt;



public class ViewControlador implements Initializable {

    @FXML
    private ListView<Atraccion> listViewAtracciones;
    @FXML
    private Button btnAgregar;
    @FXML
    private Button btnModificar;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnVerDetalle;
    @FXML
    private Button btnExportar;
    @FXML
    private Button btnVerAltaCapacidadPersonas;
    @FXML
    private Button btnVerCostoTotalMantenimiento;

    private List<Fabricante> fabricantes;
    private GestorAtracciones gestor;
    private ReporteTxt reporte;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        Lector<Fabricante> lectorFabricantes = new GestorJSON<>("fabricantes.json", Fabricante[].class);
        this.fabricantes = lectorFabricantes.cargar();

        
        this.gestor = new GestorAtracciones(new GestorBinario<Atraccion>("atracciones.bin"));
        this.reporte = new ReporteTxt();

        this.refrescar();
    }

    
    private void refrescar() {
        this.actualizarListView();
    }

    private void actualizarListView() {
        this.listViewAtracciones.getItems().clear();
        this.listViewAtracciones.getItems().addAll(this.gestor.getAtracciones());
    }

    
    private boolean exportarAltaCapacidad() {
        try {
            this.reporte.exportar(this.gestor.getAtraccionesAltaCapacidad(), ReporteTxt.PATH);
            return true;
        } catch (IOException e) {
            System.out.println("Error al exportar: " + e.getMessage());
            return false;
        }
    }

    
    private void abrirFormulario(Atraccion existente) {

        
        if (this.fabricantes.isEmpty()) {
            this.mostrarError("No se pudieron cargar los fabricantes desde fabricantes.json.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
            Parent root = loader.load();

            FormularioControlador controller = loader.getController();
            controller.setFabricantes(this.fabricantes);
            controller.setAtraccion(existente);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();

            
            if (controller.isConfirmado()) {
                Atraccion resultado = controller.getAtraccion();

                if (existente == null) {
                    if (!this.gestor.agregar(resultado)) {
                        this.mostrarError("Ya existe una atraccion con ese id.");
                        return;
                    }
                } else {
                    this.gestor.modificar(resultado);
                }

                this.refrescar();
            }

        } catch (IOException e) {
            this.mostrarError("No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    @FXML
    private void agregar() {
        this.abrirFormulario(null);
    }

    @FXML
    private void modificar() {
        Atraccion seleccionada = this.listViewAtracciones.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            this.mostrarError("Seleccioná una atraccion de la lista.");
            return;
        }
        this.abrirFormulario(seleccionada);
    }

    @FXML
    private void eliminar() {
        Atraccion seleccionado = this.listViewAtracciones.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            this.mostrarError("Seleccioná una atraccion de la lista.");
            return;
        }

        
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar eliminación");
        alerta.setHeaderText("¿Seguro que querés eliminar esta atraccion?");
        alerta.setContentText(seleccionado.getDetalle());

        Optional<ButtonType> respuesta = alerta.showAndWait();

        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            this.gestor.eliminar(seleccionado);
            this.refrescar();
        }
    }

    @FXML
    private void verDetalle() {
        Atraccion seleccionado = this.listViewAtracciones.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            this.mostrarError("Seleccioná una atraccion de la lista.");
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Detalle de la atraccion");
        alerta.setHeaderText(null);
        alerta.setContentText(seleccionado.getDetalle());
        alerta.showAndWait();
    }

    
    @FXML
    private void exportar() {
        
        try {
            this.reporte.exportar(this.gestor.getAtraccionesAltaCapacidad(), ReporteTxt.PATH);
            this.mostrarInfo("Se exportaron las atracciones de alta capacidad a " + ReporteTxt.PATH);
        } catch (IOException e){
            this.mostrarError("No se pudo exportar el archivo.");
        }
        
    }

    
    @FXML
    private void verAltaCapacidad() {
        try {
            List<String> lineas = this.reporte.leer(ReporteTxt.PATH);
            this.abrirVisor("Atracciones de alta capacidad ", lineas);
        } catch (IOException e) {
            this.mostrarError("No se pudo leer el archivo " + ReporteTxt.PATH + ": " + e.getMessage());
        }
    }

    
    @FXML
    private void verCostoMantenimientoTotal() {
        if (this.gestor.getAtracciones().isEmpty()) {
            this.mostrarInfo("No hay atracciones registradas: no se puede calcular el costo total de mantenimiento.");
            return;
        }

        List<String> lineas = new ArrayList<>();
        lineas.add("Atracciones registradas: " + this.gestor.getAtracciones().size());
        lineas.add("Costo total mantenimiento: $" + this.gestor.getCostoTotalMantenimiento());

        this.abrirVisor("Costo total mantenimiento", lineas);
    }

    
    private void abrirVisor(String titulo, List<String> lineas) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/visor.fxml"));
            Parent root = loader.load();

            VisorControlador controller = loader.getController();
            controller.setContenido(lineas);

            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            this.mostrarError("No se pudo abrir la ventana: " + e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Atención");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void mostrarInfo(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Información");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
