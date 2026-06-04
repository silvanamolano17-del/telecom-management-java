package archivos;

import com.java.clases.Cliente;
import tienda.Empresa;
import util.Utils;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class ManejoArchivos {

    
    public static void cargarClientesDesdeTexto(Empresa empresa, String nombreArchivo) throws Exception {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            throw new FileNotFoundException("Archivo no encontrado: " + nombreArchivo);
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea = br.readLine();
            if (linea == null || !linea.trim().equalsIgnoreCase("#CLIENTES")) {
                throw new IOException("El archivo debe comenzar con #CLIENTES");
            }

            while ((linea = br.readLine()) != null) {
                if (linea.trim().startsWith("#") && !linea.trim().equalsIgnoreCase("#FIN")) {
                    continue;
                }
                if (linea.trim().equalsIgnoreCase("#FIN")) {
                    break;
                }

                String[] campos = linea.split("\\*");
                if (campos.length != 3) {
                    throw new IOException("Línea con formato inválido: " + linea);
                }

                String nombre = campos[0].trim();
                String cedula = campos[1].trim();
                String direccion = campos[2].trim();

                if (empresa.buscarClientePorCedula(cedula) == null) {
                    empresa.agregarCliente(new Cliente(nombre, cedula, direccion));
                }
            }
        }
    }

   
    public static void agregarClienteAlArchivo(String nombreArchivo, Cliente cliente) throws IOException {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            throw new FileNotFoundException("El archivo no existe: " + nombreArchivo);
        }

        List<String> lineas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        }

        int indiceFin = -1;
        for (int i = 0; i < lineas.size(); i++) {
            if (lineas.get(i).trim().equalsIgnoreCase("#FIN")) {
                indiceFin = i;
                break;
            }
        }

        if (indiceFin == -1) {
            throw new IOException("El archivo no contiene la línea #FIN");
        }

        String nuevaLinea = cliente.getNombre() + " *" + cliente.getCedula() + " *" + cliente.getDireccion();
        lineas.add(indiceFin, nuevaLinea); 

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (String l : lineas) {
                bw.write(l);
                bw.newLine();
            }
        }
    }

    
     
    public static void salvarSistema(Empresa empresa, String nombreArchivo) throws Exception {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nombreArchivo))) {
            oos.writeObject(empresa);
        }
    }

    
    public static Empresa cargarSistema(String nombreArchivo) throws Exception {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nombreArchivo))) {
            return (Empresa) ois.readObject();
        }
    }
}