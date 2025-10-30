package algoritmos;

public class NodoColor <T> {

	private T nombre;
	private int grado;
	private int color = -1;//Indica que no tiene color
	private int posMatriz;
	
	public NodoColor( T nombre, int grado, int posMatriz ) {
		this.nombre = nombre;
		this.grado = grado;
		this.posMatriz = posMatriz;
	}
	
	public T getNombre() {
		return nombre;
	}
	
	public int getGrado() {
		return this.grado;
	}
	
	public int getPosMatriz() {
		return this.posMatriz;
	}

	public int getColor() {
		return this.color;
	}
	
	public void setColor(int color) {
		this.color = color;
	}
	
	public boolean tieneColor() {
		return this.color != -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
