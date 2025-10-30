package algoritmos;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Coloreo {

	public static <T> List<NodoColor<T>> obtenerGradosDeNodos(T nodos[], int matirzAdyacencia[][]) {
		List<NodoColor<T>> listaResul = new ArrayList<>();
		int grado;

		for (int i = 0; i < matirzAdyacencia.length; i++) {
			grado = 0;
			for (int j = 0; j < matirzAdyacencia[i].length; j++) {
				grado += matirzAdyacencia[i][j];
			}
			listaResul.add(new NodoColor<>(nodos[i], grado, i));
		}
		return listaResul;
	}

	public static int elegirColorNodoActual(Set<Integer> coloresVecinos, int maxColoresUsados) {

		for(int i=1; i <= maxColoresUsados; i++ ) {
			if( ! coloresVecinos.contains(i) )
				return i;
		}
		
		return maxColoresUsados + 1;// Si estan todos los colores incluidos en los vecinos entonces debe usarse
											// un nuevo color
	}

	public static <T> List<NodoColor<T>> WelshPowell(T nodos[], int grafo[][]) {
		List<NodoColor<T>> listaDeGrados;
		int maxColoresUsados = 1;
		Set<Integer> coloresVecinos = new HashSet<>();
		int[] coloreados = new int[grafo[0].length];
		int colorElegido;

		// Obtenemos el nodo y su respectivo grado
		listaDeGrados = obtenerGradosDeNodos(nodos, grafo);

		// Ordenamos la lista de mayor a menor
		listaDeGrados.sort((a, b) -> b.getGrado() - a.getGrado());

		// Empezamos a colorear
		for (NodoColor<T> nodo : listaDeGrados) {
			for (int i = 0; i < grafo[nodo.getPosMatriz()].length; i++) {
				if (grafo[nodo.getPosMatriz()][i] == 1) {// Pregunto si esta conectado
					coloresVecinos.add(coloreados[i]);
				}
			}
			// Debomos elejir un color teniendo en cuenta los colores de los demas
			colorElegido = elegirColorNodoActual(coloresVecinos, maxColoresUsados);
			nodo.setColor(colorElegido);
			
			// Si el color elegido es nuevo, marco un nuevo maximo de colores usados
			if ( colorElegido > maxColoresUsados )
				maxColoresUsados ++;

			// Marco en el vector de coloreados que nodo se coloreo
			coloreados[nodo.getPosMatriz()] = colorElegido;
			coloresVecinos.clear();
		}

		return listaDeGrados;
	}

	public static void main(String[] args) {
		/*
		 * int[][] mat = { // A B C D E F G H I J A{0,1,0,0,0,1,0,0,0,0},
		 * B{1,0,0,0,1,0,0,0,0,0}, C{0,0,0,0,0,1,1,0,0,0}, D{0,0,0,0,1,0,0,1,0,0},
		 * E{0,1,0,1,0,0,0,0,1,0}, F{1,0,1,0,0,0,1,0,1,1}, G{0,0,1,0,0,1,0,0,0,1},
		 * H{0,0,0,1,0,0,0,0,1,0}, I{0,0,0,0,1,1,0,1,0,1}, J{0,0,0,0,0,1,1,0,1,0}, };
		 * String[] Materias = {"Inteligencia Artificial Aplicada","Ciencia de Datos"
		 * ,"Innovacion y Emprendedorismo", "Seguridad Aplicada y Forensia",
		 * "Gestion de la Calidad en Procesos de Sistema"}; String[] Alumnos = {};
		 * 
		 * List<NodoColor<String>> NodosColoreados; String[] nombres = {"A","B", "C",
		 * "D", "E", "F", "G", "H", "I", "J"}; NodosColoreados=WelshPowell(nombres,
		 * mat); for( NodoColor<String> n : NodosColoreados ) { System.out.println(
		 * "Nodo: " + n.getNombre() + " Color: " + n.getColor() ); }
		 */
	}

}
