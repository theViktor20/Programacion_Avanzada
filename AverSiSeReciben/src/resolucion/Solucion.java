package resolucion;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import clasesUtiles.Alumno;
import algoritmos.Coloreo;
import algoritmos.NodoColor;

public class Solucion {

	public static int[][] armarMatrizAdyacencia( String[] nombreNodos, Alumno[] datosInscrip ){
		Map<String, Integer>indexMaterias = new HashMap<>();
		int[][] matAdy = new int [nombreNodos.length][nombreNodos.length];
		int indexA, indexB;
		
		//Setemaos las posiciones para facilitar el recorrido
		for(int i = 0; i < nombreNodos.length; i++) {
			indexMaterias.put(nombreNodos[i], i);
		}
		
		for( Alumno a : datosInscrip ) {
			List<String> materias = a.getMaterias();
			for(int i = 0; i < materias.size(); i++) {
				for( int j = i +1; j < materias.size(); j++ ) {
					indexA = indexMaterias.get( materias.get(i) );
					indexB = indexMaterias.get(materias.get(j));
					//Como es un grafo no dirigido
					matAdy[indexA][indexB]=1;
					matAdy[indexB][indexA]=1;
				}
			}
		}
		return matAdy;
	}
	
	public static void main(String[] args) {
		
		String[] materias = {"Inteligencia Artificial Aplicada","Ciencia de Datos","Innovacion y Emprendedorismo", "Seguridad Aplicada y Forensia", "Gestion de la Calidad en Procesos de Sistema"};
        Alumno[] alumnos = { new Alumno(1, "Victor", List.of( "Inteligencia Artificial Aplicada","Ciencia de Datos", "Gestion de la Calidad en Procesos de Sistema" ) ),
        		new Alumno( 2, "Miguel", List.of( "Ciencia de Datos","Innovacion y Emprendedorismo", "Seguridad Aplicada y Forensia" ) ),
        		new Alumno ( 3, "Petrona", List.of( "Inteligencia Artificial Aplicada", "Seguridad Aplicada y Forensia", "Gestion de la Calidad en Procesos de Sistema" ) )};
        int matAdyacencia[][] = armarMatrizAdyacencia(materias, alumnos);
        
        List<NodoColor<String>> materiasConHorario = Coloreo.WelshPowell(materias, matAdyacencia);
        for( NodoColor<String> nodo : materiasConHorario ) {
        	System.out.println("La materia: "+ nodo.getNombre() +" debera dictarse en la comision: " + nodo.getColor());
        }
        
	}

}
