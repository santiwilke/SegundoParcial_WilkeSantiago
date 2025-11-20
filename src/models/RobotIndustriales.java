package models;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 *
 * @author Santi
 */
public class RobotIndustriales extends Robot implements SerializableJSON, SerializableCSV{

    private int capacidadCarga;

    public RobotIndustriales(int capacidadCarga, String nombre, int nivelEnergia, int numeroSerie) {
        super(nombre, nivelEnergia, numeroSerie);
        this.capacidadCarga = capacidadCarga;
    }
    public RobotIndustriales() {
    }
    public int getCapacidadCarga() {
        return capacidadCarga;
    }
    public void setCapacidadCarga(int capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("capacidad de Carga=").append(capacidadCarga);
        sb.append('}');
        return sb.toString();
    }
    
        @Override
    public String toJSON() {
        JsonObject obj = JsonParser.parseString(new Gson().toJson(this)).getAsJsonObject();
        obj.addProperty("tipo", "Domestico");
        return obj.toString();
}

    @Override
    public SerializableJSON fromJSON(String json) {
        return new Gson().fromJson(json, RobotIndustriales.class);
}
    
    @Override
    public String toCSV() {
            return String.join(";","Robot industrial",String.valueOf(getCapacidadCarga()),getNombre(), String.valueOf(getNivelEnergia()), 
                    String.valueOf(getNumeroSerie()));
    }
    @Override
    public RobotIndustriales fromCSV(String linea) {
    String[] p = linea.split(";");
    return new RobotIndustriales(
            Integer.parseInt(p[1]), // capacidad
            p[2], // Nombre
            Integer.parseInt(p[3]), // NivelEnergia
            Integer.parseInt(p[4]) // NumeroSerie
            
    );
}
    
}
