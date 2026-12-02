public class Libro{

	private String titulo;
	private int paginas;

	public Libro(){

		this("Sin título", 0);      //      llama al otro constructor (SIEMPRE en la 1ra linea)

	}

	/*
    Trampa: Si borrás el public Libro(), hacer new Libro() no compila 
    xq al escribir uno con parámetros perdiste el constructor por defecto
	*/

	public Libro(String titulo, int paginas) {

		this.titulo = titulo;
		this.paginas = paginas;

	}

}