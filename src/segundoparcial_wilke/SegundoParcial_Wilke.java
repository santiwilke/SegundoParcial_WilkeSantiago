package segundoparcial_wilke;

import controllers.PrincipalController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class SegundoParcial_Wilke extends Application{
    
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/principal.fxml"));
        Parent root = loader.load();
        PrincipalController controller = loader.getController();
        
        stage.setScene(new Scene(root));
        stage.setTitle("[Gestor de robots] --- [🤖LABORATORIO SKYNET🤖]");
        stage.setOnCloseRequest(e -> controller.guardarDatos());// evento al cerrar stage
        stage.show();
        controller.cargarDatos();
    }
    
    public static void main(String[] args) {
        launch(args); 
    }
    
}
