package ar.com.unpaz;

public interface ClienteService {
    void cargarClientesDesdeArchivo(String rutaArchivo);
    void mostrarClientes();
    void mostrarClienteMayorSaldo(); 
}