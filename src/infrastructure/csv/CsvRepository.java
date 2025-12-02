package infrastructure.csv;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase base para gestión de archivos CSV
 */
public abstract class CsvRepository<T> {
    
    protected final String filePath;
    protected final String separator;
    
    public CsvRepository(String filePath) {
        this.filePath = filePath;
        this.separator = ",";
        inicializarArchivo();
    }
    
    /**
     * Inicializa el archivo CSV si no existe
     */
    private void inicializarArchivo() {
        try {
            Path path = Paths.get(filePath);
            Files.createDirectories(path.getParent());
            
            if (!Files.exists(path)) {
                Files.createFile(path);
                escribirEncabezado();
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al inicializar archivo CSV: " + filePath, e);
        }
    }
    
    /**
     * Escribe el encabezado del archivo CSV
     */
    protected abstract void escribirEncabezado() throws IOException;
    
    /**
     * Convierte una línea CSV a una entidad
     */
    protected abstract T lineaAEntidad(String linea);
    
    /**
     * Convierte una entidad a una línea CSV
     */
    protected abstract String entidadALinea(T entidad);
    
    /**
     * Obtiene el ID de una entidad
     */
    protected abstract String obtenerId(T entidad);
    
    /**
     * Lee todas las entidades del archivo
     */
    protected List<T> leerTodos() {
        List<T> entidades = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            // Saltar encabezado
            String linea = reader.readLine();
            
            // Leer entidades
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    entidades.add(lineaAEntidad(linea));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al leer archivo CSV: " + filePath, e);
        }
        return entidades;
    }
    
    /**
     * Escribe todas las entidades al archivo
     */
    protected void escribirTodos(List<T> entidades) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Escribir encabezado
            writer.write(obtenerEncabezado());
            writer.newLine();
            
            // Escribir entidades
            for (T entidad : entidades) {
                writer.write(entidadALinea(entidad));
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al escribir archivo CSV: " + filePath, e);
        }
    }
    
    /**
     * Obtiene el encabezado del CSV
     */
    protected abstract String obtenerEncabezado();
    
    /**
     * Guarda una entidad
     */
    protected T guardar(T entidad) {
        List<T> entidades = leerTodos();
        entidades.add(entidad);
        escribirTodos(entidades);
        return entidad;
    }
    
    /**
     * Actualiza una entidad existente
     */
    protected T actualizar(T entidad) {
        List<T> entidades = leerTodos();
        String id = obtenerId(entidad);
        
        entidades = entidades.stream()
            .map(e -> obtenerId(e).equals(id) ? entidad : e)
            .collect(Collectors.toList());
        
        escribirTodos(entidades);
        return entidad;
    }
    
    /**
     * Elimina una entidad por ID
     */
    protected void eliminar(String id) {
        List<T> entidades = leerTodos();
        
        entidades = entidades.stream()
            .filter(e -> !obtenerId(e).equals(id))
            .collect(Collectors.toList());
        
        escribirTodos(entidades);
    }
    
    /**
     * Escapa un valor para CSV
     */
    protected String escapar(String valor) {
        if (valor == null) {
            return "";
        }
        if (valor.contains(",") || valor.contains("\"") || valor.contains("\n")) {
            return "\"" + valor.replace("\"", "\"\"") + "\"";
        }
        return valor;
    }
    
    /**
     * Des-escapa un valor de CSV
     */
    protected String desescapar(String valor) {
        if (valor == null || valor.isEmpty()) {
            return "";
        }
        if (valor.startsWith("\"") && valor.endsWith("\"")) {
            return valor.substring(1, valor.length() - 1).replace("\"\"", "\"");
        }
        return valor;
    }
    
    /**
     * Divide una línea CSV respetando comillas
     */
    protected String[] dividirLinea(String linea) {
        List<String> valores = new ArrayList<>();
        StringBuilder valorActual = new StringBuilder();
        boolean dentroComillas = false;
        
        for (int i = 0; i < linea.length(); i++) {
            char c = linea.charAt(i);
            
            if (c == '"') {
                dentroComillas = !dentroComillas;
                valorActual.append(c);
            } else if (c == ',' && !dentroComillas) {
                valores.add(desescapar(valorActual.toString()));
                valorActual = new StringBuilder();
            } else {
                valorActual.append(c);
            }
        }
        
        valores.add(desescapar(valorActual.toString()));
        return valores.toArray(new String[0]);
    }
}
