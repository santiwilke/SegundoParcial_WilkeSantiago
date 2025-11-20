package models;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 *
 * @author Santi
 */
public class RobotDomesticos extends Robot implements SerializableJSON, SerializableCSV {

    private int cantidadTraeasDomesticas;

    public RobotDomesticos(int cantidadTraeasDomesticas, String nombre, int nivelEnergia, int numeroSerie) {
        super(nombre, nivelEnergia, numeroSerie);
        this.cantidadTraeasDomesticas = cantidadTraeasDomesticas;
    }
    public RobotDomesticos() {
        
    }

    public int getCantidadTraeasDomesticas() {
        return cantidadTraeasDomesticas;
    }

    public void setCantidadTraeasDomesticas(int cantidadTraeasDomesticas) {
        this.cantidadTraeasDomesticas = cantidadTraeasDomesticas;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("cantidad Traeas Domesticas=").append(cantidadTraeasDomesticas);
        sb.append('}');
        return sb.toString();
    }
    
    @Override
    public String toJSON() {
        JsonObject obj = JsonParser.parseString(new Gson().toJson(this)).getAsJsonObject();
        obj.addProperty("tipo", "Industrial");
        return obj.toString();
    }

    @Override
    public SerializableJSON fromJSON(String json) {
        return new Gson().fromJson(json, RobotDomesticos.class);
}
    
    @Override
    public String toCSV() {
            return String.join(";","Robot domestico",String.valueOf(getCantidadTraeasDomesticas()),getNombre(), String.valueOf(getNivelEnergia()), 
                    String.valueOf(getNumeroSerie()));
    }
    @Override
    public RobotIndustriales fromCSV(String linea) {
    String[] p = linea.split(";");
    return new RobotIndustriales(
            Integer.parseInt(p[1]), // CantidadTraeasDomesticas
            p[2], // Nombre
            Integer.parseInt(p[3]), // NivelEnergia
            Integer.parseInt(p[4]) // NumeroSerie
            
    );
}
}
