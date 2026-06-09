package Service;

import java.util.List;

public interface PersonaService {
	void mostrarTodas();
	void mostrarSoloNombres();
	void mostrarMayoresDeEdad();
	void mostrarNombresMayoresdeEdad();
	void mostrarNombresEnMayusculas();
	void indicarCantidadMayoresDeEdad();
	List<String> obtenerListaNombres();
	void verificarMenoresDeDiezAnios();
	void cargarDesdeArchivo(String rutaArchivo);
}
