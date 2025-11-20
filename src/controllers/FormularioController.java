package controllers;

import exception.DatosInvalidosException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.Robot;
import models.RobotDomesticos;
import models.RobotIndustriales;


public class FormularioController implements Initializable {
    
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtNivelEnergia;
    @FXML
    private TextField txtNumeroSerie;
    @FXML
    private TextField txtDatoExtra;

    @FXML
    private ChoiceBox<String> cbTipo;
    
    @FXML
    private Button btnAceptar;
    @FXML
    private Button btnCancelar;
    
    @FXML
    private Label lblDatoExtra;
    private Robot robot;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        cbTipo.getItems().addAll("Robot domestico", "Robot industrial");
        cbTipo.setValue("Seleccione un tipo");
        btnAceptar.setOnAction(e->aceptar());
        btnCancelar.setOnAction(e->cancelar());
        
    }    
    
    @FXML
    public void onTipoCambiado(){
        actualizarEtiquetaDatoExtra(cbTipo.getValue());
    }
    private void actualizarEtiquetaDatoExtra(String tipo){
        switch(tipo){
            case "Robot domestico" -> lblDatoExtra.setText("Cantidad de tareas:");
            case "Robot industrial" -> lblDatoExtra.setText("Capacidad de carga:");
            default -> lblDatoExtra.setText("Dato extra:");
        }
    }
    public void setProductoOriginal(Robot r){
        this.robot = r;
        this.txtNumeroSerie.setDisable(true);
        this.cbTipo.setDisable(true);
        if(r != null){
            txtNombre.setText(r.getNombre());
            txtNivelEnergia.setText(String.valueOf(r.getNivelEnergia()));
            txtNumeroSerie.setText(String.valueOf(r.getNumeroSerie()));
            
            if(r instanceof RobotDomesticos robot){
                cbTipo.setValue("Robot domestico");
                txtDatoExtra.setText(String.valueOf(((RobotDomesticos) r).getCantidadTraeasDomesticas()));          
            }else if(r instanceof RobotIndustriales robot){
            cbTipo.setValue("Robot industrial");
            txtDatoExtra.setText(String.valueOf(((RobotIndustriales) r).getCapacidadCarga()));            
        }
        }
    }
    @FXML
    private void aceptar(){
        
    try {
        String nombre = txtNombre.getText();
        int nivelEnergia = Integer.parseInt(txtNivelEnergia.getText());
        int numeroSerie = Integer.parseInt(txtNumeroSerie.getText());
        String tipo = cbTipo.getValue();
        int datoExtra = Integer.parseInt(txtDatoExtra.getText());

        // VALIDACIONES ANTES DE CREAR O MODIFICAR
        if (nivelEnergia < 0 || nivelEnergia > 100) {
            throw new DatosInvalidosException("El nivel de energía debe estar entre 0 y 100.");
        }

        if (numeroSerie <= 0) {
            throw new DatosInvalidosException("El número de serie debe ser positivo.");
        }

        // MODIFICAR ROBOT EXISTENTE
        if (robot != null) {
            robot.setNombre(nombre);
            robot.setNivelEnergia(nivelEnergia);
            robot.setNumeroSerie(numeroSerie);

            switch (tipo) {
                case "Robot domestico" ->
                    ((RobotDomesticos) robot).setCantidadTraeasDomesticas(datoExtra);
                case "Robot industrial" ->
                    ((RobotIndustriales) robot).setCapacidadCarga(datoExtra);
            }

        } else { // CREAR ROBOT NUEVO
            switch (tipo) {
                case "Robot domestico" ->
                    robot = new RobotDomesticos(datoExtra, nombre, nivelEnergia, numeroSerie);
                case "Robot industrial" ->
                    robot = new RobotIndustriales(datoExtra, nombre, nivelEnergia, numeroSerie);
            }
        }

        cerrar();

    } catch (DatosInvalidosException e) {
        mostrarError(e.getMessage());
    } catch (NumberFormatException e) {
        mostrarError("Los campos numéricos deben contener valores válidos.");
    }
}
    @FXML
    private void cancelar(){
        this.robot = null;
        cerrar();
    }
    private void cerrar() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }
    public Robot getRobot(){
        return robot;
    }
    
    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de validación");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
}
}
    

