package ar.com.unpaz;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

public class ClienteServiceImpl implements ClienteService {
    private ArrayList<Cliente> listaClientes = new ArrayList<>();

    @Override
    public void cargarClientesDesdeArchivo(String rutaArchivo) {
        File archivo = new File(rutaArchivo);
        
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            
            while ((linea = br.readLine()) != null) {
            	if (linea.trim().isEmpty()) {
                    continue; 
                }
                String[] datos = linea.split(";");
                
                int id = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                double saldo = Double.parseDouble(datos[2]);
                
                listaClientes.add(new Cliente(id, nombre, saldo));
            }
            System.out.println("Archivo leido con éxito. Clientes cargados: " + listaClientes.size());
            
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    @Override
    public void mostrarClientes() {
        if (listaClientes.isEmpty()) {
            System.out.println("No hay clientes en el sistema.");
        } else {
            listaClientes.stream().forEach(c -> System.out.println(c));
        }
    }

    @Override
    public void mostrarClienteMayorSaldo() {
        if (listaClientes.isEmpty()) {
            System.out.println("No hay datos cargados en el sistema.");
            return; 
        }
        
        Optional<Cliente> conMayorSaldo = listaClientes.stream()
                .max((c1, c2) -> Double.compare(c1.getSaldo(), c2.getSaldo()));

        if (conMayorSaldo.isPresent()) {
            System.out.println("El cliente con mayor saldo es: " + conMayorSaldo.get());
        }
    }    
}