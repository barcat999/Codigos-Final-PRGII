public class Producto{
    
    private String nombre;      //      de instancia: una copia por cada new
    public static int cantidadProductos = 0;        //      de clase: unica variable compartida por todos
    public final double iva = 0.21;     //      constante: no se puede reasignar
    
    public Producto(String nombre){
     
        this.nombre = nombre;
     
        cantProductos++;        //      suma sobre la misma variable global de la clase
        
    }
    
    //      en el main:
    Producto p1 = new Producto("Mouse");
    Producto p2 = new Producto("Teclado");
    System.out.println(Producto.cantProductos);     //      imprime 2
    
}