
package controllers;

import exception.RobotDuplicadoException;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import models.Laboratorio;
import models.Robot;
import models.RobotDomesticos;
import models.RobotIndustriales;
import models.SerializableCSV;
import utils.ServicioCSV;


public class MantenimientoController implements Initializable {

    
    @FXML
    private Button btnVolver;  
    @FXML
    private ListView<Robot> listViewMantenimiento;
    private Laboratorio laboratorio = new Laboratorio();
    private ServicioCSV<SerializableCSV> servicio;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.laboratorio = new Laboratorio();
        this.servicio = new ServicioCSV<>();
        this.cargarDatos();
        this.cargarRobotsMantenimiento(); 
        cargarRobotsMantenimiento();
    }    
    
    @FXML
    private void volver(){
        cerrar();
    }
    
    
    private void agregarALista(){
       
        
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/mantenimiento.fxml"));
            Parent root = loader.load();
            FormularioController controller = loader.getController();
            Robot nuevo = controller.getRobot();

                if(nuevo!=null){
                    if(!laboratorio.getRobots().contains(nuevo)){
                        laboratorio.agregarRobotMantenimiento(nuevo);
                        this.guardarDatos();
                        cargarRobotsMantenimiento();
                    }   
                } 
        }catch(IOException e) {
            e.getMessage();
        }   
    }
    
    private void cerrar() {
        Stage stage = (Stage) btnVolver.getScene().getWindow();
        stage.close();
    }

    public void guardarDatos(){
        List<SerializableCSV> datos = new ArrayList<>();
        for (Robot p : laboratorio.getRobots()) {
            if(p instanceof SerializableCSV s ){
                datos.add(s);
            }
        }
        try {
            servicio.guardar("mantenimiento.csv", datos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void cargarDatos(){
        List<Robot> productos = new ArrayList<>();
        
        try {
            for(String linea : servicio.cargar("mantenimiento.csv")){
                if(linea == null || linea.isEmpty())continue;
                
                String[] partes = linea.split(";");
                String tipo = partes[0];
                Robot p = null;
                
                switch (tipo){
                    case "Robot domestico":
                        p = new RobotDomesticos().fromCSV(linea);
                        break;
                    case "Robot industrial":
                        p = new RobotIndustriales().fromCSV(linea);
                        break;
                    default:
                        System.out.println("Tipo desconocido..."+tipo);
                }
                if(p != null){
                    productos.add(p);
                }                
            }
            laboratorio = new Laboratorio();
            laboratorio.getRobots().addAll(productos);
            cargarRobotsMantenimiento();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void cargarRobotsMantenimiento(){
        listViewMantenimiento.getItems().clear();
        listViewMantenimiento.getItems().addAll(
        );
}
}
