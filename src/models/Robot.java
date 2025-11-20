package models;

import com.google.gson.Gson;

public class Robot implements SerializableJSON{
    
    private String nombre;
    private int nivelEnergia;
    private int numeroSerie;

    public Robot(String nombre, int nivelEnergia, int numeroSerie) {
        this.nombre = nombre;
        this.nivelEnergia = nivelEnergia;
        this.numeroSerie = numeroSerie;
    }
    public Robot() {
    }    
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getNivelEnergia() {
        return nivelEnergia;
    }
    public void setNivelEnergia(int nivelEnergia) {
        this.nivelEnergia = nivelEnergia;
    }
    public int getNumeroSerie() {
        return numeroSerie;
    }
    public void setNumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + this.numeroSerie;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Robot other = (Robot) obj;
        return this.numeroSerie == other.numeroSerie;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[Robot]");
        sb.append(" nombre: ").append(nombre);
        sb.append(" nivel de Energia: ").append(nivelEnergia);
        sb.append(" numero de Serie: ").append(numeroSerie);
        sb.append('}');
        return sb.toString();
    }
    
    @Override
    public String toJSON() {
        return new Gson().toJson(this);
    }

    @Override
    public SerializableJSON fromJSON(String json) {
        return new Gson().fromJson(json, this.getClass());
}
    

    
}
