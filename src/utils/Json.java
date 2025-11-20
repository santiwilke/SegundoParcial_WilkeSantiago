package utils;

import com.google.gson.Gson;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import models.SerializableJSON;

public class Json<T> {

    private final Gson gson = new Gson();

    public void guardar(String archivo, List<T> objetos) throws IOException {
        try (FileWriter writer = new FileWriter(archivo)) {
            gson.toJson(objetos, writer);
        }
    }

    public List<T> cargar(String archivo, Class<T[]> clazzArray) {
        List<T> lista = new ArrayList<>();

        try (FileReader reader = new FileReader(archivo)) {
            T[] array = gson.fromJson(reader, clazzArray);

            if (array != null) {
                lista.addAll(Arrays.asList(array));
            }

        } catch (Exception e) {
            System.out.println("Archivo JSON no encontrado, se crea vacío.");
        }

        return lista;
    }
    
    public List<String> cargarComoTexto(String archivo) {
    List<String> lista = new ArrayList<>();

    try (FileReader reader = new FileReader(archivo)) {
        String[] array = gson.fromJson(reader, String[].class);

        if (array != null) {
            lista.addAll(Arrays.asList(array));
        }

    } catch (Exception e) {
        System.out.println("Archivo JSON no encontrado, se crea vacío.");
    }

    return lista;
}

}