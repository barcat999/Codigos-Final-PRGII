import java.util.ArrayList;
import java.util.List;

public class Pila<T>{      //      1. EL TAD: Define qué operaciones existen (oculta la estructura interna)

    private List<T> elementos = new ArrayList<>();      //      implementacion interna oculta mediante composicion y programacion contra interfaz

    public void apilar(T dato){

        elementos.add(dato);        //      agrega al tope (final de la lista)
    
    }

    public T desapilar(){

        if(estaVacia()){

            throw new IllegalStateException("La pila esta vacia");
        
        }
    
        return elementos.remove(elementos.size() - 1);      //      saca del tope
    
    }

    public boolean estaVacia(){
    
        return elementos.isEmpty();
    
    }

    //      variable declarada con el TAD (Interfaz) e instanciada con una estructura concreta
    List<String> nombres = new ArrayList<>();       //      internamente usa un arreglo dinámico
    nombres = new LinkedList<>();       //      cambia a lista doblemente enlazada sin afectar el resto del código

}