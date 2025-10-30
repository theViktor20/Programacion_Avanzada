package clasesUtiles;

import java.util.List;

public class Alumno {

	private int dni;
	private String nombre;
	private List<String>materias;
	
	
	
	public Alumno(int dni, String nombre, List<String> materias) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.materias = materias;
	}

	public int getDni() {
		return dni;
	}

	public void setDni(int dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<String> getMaterias() {
		return materias;
	}

	public void setMaterias(List<String> materias) {
		this.materias = materias;
	}

	public static void main(String[] args) {

	}

}
