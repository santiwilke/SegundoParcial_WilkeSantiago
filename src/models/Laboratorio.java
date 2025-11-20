package models;
import exception.RobotDuplicadoException;
import java.util.ArrayList;
import java.util.List;


public class Laboratorio {
    
    private List<Robot> robots = new ArrayList<>();
    private List<Robot> robotsMantenimiento = new ArrayList<>();
    public void agregarProducto(Robot r)throws RobotDuplicadoException{
        if(robots.contains(r)){
            throw new RobotDuplicadoException("El producto:"+r.getNombre()+" ya se encuentra en el almacen");
        }else{
            robots.add(r);
        }                
    }
    public void agregarRobotMantenimiento(Robot r){
        if (r.getNivelEnergia() < 20 && !robotsMantenimiento.contains(r)) {
            robotsMantenimiento.add(r);
        }
    }
    public void eliminarProducto(Robot r){
        robots.remove(r);
    }
    public List<Robot> getRobots(){
        return robots;
    }
}