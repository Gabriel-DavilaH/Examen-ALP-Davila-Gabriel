import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorArchivos {

    private String ruta;

    public GestorArchivos(String ruta) {
        this.ruta = ruta;
    }

    
    public boolean guardar(ArrayList<Estudiante> lista) {
        File archivo = new File(ruta);
        File carpeta = archivo.getParentFile();
        if (carpeta != null && !carpeta.exists()) {
            carpeta.mkdirs();
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (int i = 0; i < lista.size(); i++) {
                bw.write(lista.get(i).aLineaArchivo());
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Estudiante> cargar() {
        ArrayList<Estudiante> lista = new ArrayList<Estudiante>();
        File archivo = new File(ruta);

        if (!archivo.exists()) {
            System.out.println("Archivo de datos no encontrado. Se iniciara con una lista vacia.");
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int numLinea = 0;
            while ((linea = br.readLine()) != null) {
                numLinea++;
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                if (partes.length != 5) {
                    System.out.println("Linea " + numLinea + " ignorada (formato incorrecto).");
                    continue;
                }
                try {
                    int[] notas = new int[3];
                    for (int i = 0; i < 3; i++) {
                        notas[i] = Integer.parseInt(partes[i + 2].trim());
                        if (notas[i] < 0 || notas[i] > 20) {
                            throw new NumberFormatException("nota fuera de rango");
                        }
                    }
                    String codigo = partes[0].trim();
                    boolean repetido = false;
                    for (int i = 0; i < lista.size(); i++) {
                        if (lista.get(i).getCodigo().equalsIgnoreCase(codigo)) {
                            repetido = true;
                        }
                    }
                    if (repetido) {
                        System.out.println("Linea " + numLinea + " ignorada (codigo repetido).");
                        continue;
                    }
                    lista.add(new Estudiante(codigo, partes[1].trim(), notas));
                } catch (NumberFormatException ex) {
                    System.out.println("Linea " + numLinea + " ignorada (notas invalidas).");
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        return lista;
    }
}
