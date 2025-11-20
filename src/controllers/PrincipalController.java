/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import exception.RobotDuplicadoException;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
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
import models.Laboratorio;
import models.Robot;
import models.RobotDomesticos;
import models.RobotIndustriales;
import models.SerializableJSON;
import utils.Json;


public class PrincipalController implements Initializable {

    
    @FXML
    private Button btnAgregar;
    @FXML
    private Button btnModificar;
    @FXML
    private Button btnEliminar;  
    @FXML
    private Button btnMantenimiento;  
    
    @FXML
    private ListView<Robot> listViewRobots;
    
    private Json<String> servicioJSON = new Json<>();
    
    private Laboratorio laboratorio = new Laboratorio();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        this.laboratorio = new Laboratorio();
        this.servicioJSON = new Json<>();
        this.cargarDatos();
        refrescarTabla();
        
    }    
    @FXML
    private void agregar(ActionEvent event){
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
            Parent root = loader.load();
            FormularioController controller = loader.getController();
            
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Agregar Robot");
            stage.setScene(new Scene(root));
            stage.showAndWait();
            
            Robot nuevo = controller.getRobot();
            
            if(nuevo!=null){
                if(!laboratorio.getRobots().contains(nuevo)){
                    laboratorio.agregarProducto(nuevo);
                    laboratorio.agregarRobotMantenimiento(nuevo);
                    this.guardarDatos();
                    refrescarTabla();
                }   
            }            
        } catch (IOException | RobotDuplicadoException e) {
            e.printStackTrace();
        }
        
        
        
    }
    @FXML
    private void modificar(ActionEvent event){
              
        Robot seleccionado = listViewRobots.getSelectionModel().getSelectedItem();
        if(seleccionado != null){
            try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
            Parent root = loader.load();
            FormularioController controller = loader.getController();
            controller.setProductoOriginal(seleccionado);
            
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Modificar Robot");
            stage.setScene(new Scene(root));
            stage.showAndWait();
            
            Robot resultado = controller.getRobot();
            System.out.println(resultado);
            if(resultado != null){
                if(!this.laboratorio.getRobots().contains(resultado)){
                    this.laboratorio.getRobots().add(resultado);
                }
                this.guardarDatos();
                refrescarTabla();
            }
           
        } catch (IOException e) {
            e.printStackTrace();
        }
        }
    }
    @FXML
    private void eliminar(ActionEvent event){
        
        Robot seleccionado = listViewRobots.getSelectionModel().getSelectedItem();
        if(seleccionado != null){
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.setTitle("Confimar eliminacion");
            alerta.setHeaderText("Estas seguro que quieres eliminar el robot:"+seleccionado.getNombre());
            alerta.setContentText(seleccionado.toString());
            
            Optional<ButtonType> resultado = alerta.showAndWait();
            if(resultado.isPresent()&&resultado.get()==ButtonType.OK){
                this.laboratorio.eliminarProducto(seleccionado);
                this.guardarDatos();
                refrescarTabla();
            }            
        }   
        
    }        
    @FXML    
    private void verMantenimiento(ActionEvent event){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/mantenimiento.fxml"));
            Parent root = loader.load();
            MantenimientoController controller = loader.getController();
            
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Robots a mantener");
            stage.setScene(new Scene(root));
            stage.showAndWait();
            
            
                       
        } catch (IOException  e) {
            e.printStackTrace();
        }
        
    
    }
    
    public void guardarDatos() {
        
        String archivo = System.getProperty("user.home") + "/robots.json";
        
        List<String> datos = new ArrayList<>();

        for (Robot r : laboratorio.getRobots()) {
            if (r instanceof SerializableJSON s) {
                datos.add(s.toJSON());
            }
        }

        try {
            servicioJSON.guardar("robots.json", datos);
        } catch (IOException e) {
            e.printStackTrace();
        }
}
    public void cargarDatos() {
        
        String archivo = System.getProperty("user.home") + "/robots.json";
        
        List<Robot> robots = new ArrayList<>();

        try {
            List<String> datosLeidos = servicioJSON.cargarComoTexto("robots.json");

            for (String json : datosLeidos) {

                JsonObject obj = JsonParser.parseString(json).getAsJsonObject();
                String tipo = obj.get("tipo").getAsString();

                Robot r = null;

                switch (tipo) {
                    case "Domestico":
                        r = new Gson().fromJson(json, RobotDomesticos.class);
                        break;

                    case "Industrial":
                        r = new Gson().fromJson(json, RobotIndustriales.class);
                        break;
                }

                if (r != null) robots.add(r);
            }

            laboratorio = new Laboratorio();
            laboratorio.getRobots().addAll(robots);

            refrescarTabla();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void refrescarTabla() {
        listViewRobots.getItems().clear();
        listViewRobots.getItems().addAll(laboratorio.getRobots());
    }
}
