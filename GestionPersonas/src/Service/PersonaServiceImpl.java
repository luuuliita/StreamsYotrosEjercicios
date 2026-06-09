package Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import model.Persona;

public class PersonaServiceImpl implements PersonaService {
		private List<Persona> lista;
		public PersonaServiceImpl() {
			this.lista = new ArrayList<>();
		}
		
		public void cargarDesdeArchivo(String rutaArchivo) {
			try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))){
				String linea;
				while ((linea = br.readLine()) != null ) {
					if (linea.trim().isEmpty()) {
						continue;
					}
			String [] partes = linea.split(";");
			int id = Integer.parseInt(partes[0]);
			
			String nombre = partes[1];
			int edad = Integer.parseInt(partes[2]);
			lista.add(new Persona(id, nombre, edad));
			}
				System.out.println("Archivo cargado exitosamente. Lista: " + lista.size());
		}
		catch(IOException e) {
		System.out.println("error al leer el archivo" + e.getMessage());
		}
	}
				
		public void mostrarTodas() {
			if (lista.isEmpty()) {
				System.out.println("la lista esta vacia");
				return;
			}
			lista.stream().forEach(System.out::println);
		}
		
		public void mostrarSoloNombres() {
			if (lista.isEmpty()) {
				System.out.println("la lista esta vacia");
				return;
			}
			lista.stream()
			.map(Persona::getNombre)
			.forEach(System.out::println);
		}
		
		public void mostrarMayoresDeEdad() {
			if (lista.isEmpty()) {
				System.out.println("la lista esta vacia");
				return;
			}
			lista.stream()
			.filter(p -> p.getEdad()>=18 )
			.forEach(System.out::println);
		}
		
		public void mostrarNombresMayoresdeEdad() {
			
			if (lista.isEmpty()) {
				System.out.println("la lista esta vacia");
				return;
			}
			lista.stream()
			.filter(p -> p.getEdad()>=18 )
			.map(Persona::getNombre)
			.forEach(System.out::println);
		}
			
		public void mostrarNombresEnMayusculas() {
			if (lista.isEmpty()) {
				System.out.println("la lista esta vacia");
				return;
			}
			lista.stream()
			.map(p -> p.getNombre().toUpperCase())
			.forEach(System.out::print);
			}
		public void indicarCantidadMayoresDeEdad() {
			if (lista.isEmpty()) {
				System.out.println("la lista esta vacia");
				return;
			}
			long espacioCantidad = lista.stream()
			.filter(p-> p.getEdad()>=18)
			.count();
			System.out.println("Cantidad de personas mayores de edad: " + espacioCantidad);
		}
		
		public void verificarMenoresDeDiezAnios() {
			if (lista.isEmpty()) {
				System.out.println("La lista esta vacia");
				return;
			}
		boolean existeMenor = lista.stream() 
				.anyMatch(p -> p.getEdad()<10);
			if (existeMenor) {
				System.out.println("Existen menores a diez años");
			}
			else {
				System.out.println("No existen menores de diez años");
			}	
		}
		
		public List<String> obtenerListaNombres() {
				if (lista.isEmpty()) {
					System.out.println("La lista esta vacia");
					return new ArrayList<>();
		}
				return lista.stream()
				.map(Persona::getNombre)
				.collect(Collectors.toList());
		}}
