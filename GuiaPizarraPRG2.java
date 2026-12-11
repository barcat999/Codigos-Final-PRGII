//codigos ejemplos de practica para el final

/*INDICE*/
// UNIDAD 1: Linea 9
// UNIDAD 2: Linea 552
// UNIDAD 3: Linea 905
// UNIDAD 4: Linea 1186

/*CODIGOS PRACTICA UNIDAD 1*/

/*FUNDAMENTOS DE POO*/
public class Persona{       //      clase -> plantilla o modelo
    
    private String nombre;      //      atributo -> caracteristica o estado
    private int edad;       //      atributo
    
    public Persona(String nombre , int edad){       //      constructor -> metodo especial que inicializa el objeto al crearlo con 'new'
        
        this.nombre = nombre;
        this.edad = edad;
        
    }
    
    public void saludar(){      //      metodo -> comportamiento o accion
        
        System.out.println("Hola, soy " + nombre + " y tengo " + edad + " años.");
        
    }
    
}

public class Main{
    
    public static void main(String[] args){
        
        //      instanciacion -> creacion de un objeto en memoria usando 'new'
        Persona p1 = new Persona("Ana" , 22);       //      p1 -> objeto (instancia concreta de la clase Persona)
        
        p1.saludar();       //      llamada al metodo sobre el objeto
        
    }
    
}

/*-----------------------------------------------------------------*/

/*ENCAPSULAMIENTO - OCULTAMIENTO - ABSTRACCION*/
public class CuentaBancaria{        //     encapsulamiento -> agrupa atributos y metodos dentro de una misma clase
    
    private double saldo;       //      ocultamiento -> restringe el acceso directo a los atributos mediante modificadores
    //private -> para que un atributo o metodo solamente pueda utilizarse directamente desde dentro de su propia clase
    
    //public CuentaBancaria(double saldo){..}
    
    public void depositar(double monto){         
        
        if(monto > 0) saldo = saldo + monto;
        
    }
    
    public double consultarSaldo(){
        
        return saldo;
    
    }
    
}

public class Main{
    
    public static void main(String[] args){

        CuentaBancaria cuenta = new CuentaBancaria();

        cuenta.depositar(1000);     //      abstraccion -> permite representar las caracteristicas esenciales de un objeto ocultando los detalles internos de implementacion

        System.out.println("Saldo: " + cuenta.consultarSaldo());
        
    }
    
}

/*
- Encapsulamiento: agrupamos los datos (saldo) y los metodos (depositar y consultarSaldo) dentro de una misma clase
- Ocultamiento: declaramos saldo como private, por lo que no se puede acceder directamente desde otra clase
    Para interactuar con el utilizamos metodos publicos
- Abstraccion: representamos las caracteristicas esenciales de un objeto sin mostrar todos los detalles de su funcionamiento    
*/

/*-----------------------------------------------------------------*/

/*SOBRECARGA (OVERLOADING) -> mismo nombre de metodo o constructor en la misma clase , pero con distinta lista de parametros (cantidad o tipo u orden)*/
// -> la sobrecarga es un ejemplo de ligadura estatica , porque Java determina que version utilizar durante la compilacion

//sobrecarga de metodos -> consiste en definir varios metodos con el mismo nombre , pero con diferentes parametros (cantidad o tipos)
public class Calculadora{

    public int sumar(int a , int b){
        
        return a + b;
        
    }
    public double sumar(double a , double b){
        
        return a + b;
        
    }
    public int sumar(int a , int b , int c){
        
        return a + b + c;
        
    }

}

//sobrecarga de constructores -> consiste en definir varios constructores con diferentes parametros para inicializar objetos de distintas maneras
public class Persona{

    private String nombre;
    private int edad;

    public Persona(){       //      constructor 1
        
        nombre = "Sin nombre";
        edad = 0;
        
    }
    public Persona(String nombre){          //      constructor 2
        
        this.nombre = nombre;
        edad = 0;
        
    }
    public Persona(String nombre , int edad){       //      constructor 3
        
        this.nombre = nombre;
        this.edad = edad;
        
    }

}

/*-----------------------------------------------------------------*/

/*HERENCIA -> mecanismo que permite que una clase (hija) herede atributos y metodos
de otra clase (padre) , permitiendo reutilizar codigo*/
public class Vehiculo{
    
    private String marca;
    
    public Vehiculo(String marca){
        
        this.marca = marca;
        
    }
    
    public String getMarca(){
        
        return this.marca;
        
    }
    
    public void arrancar(){
        
        System.out.println("Encendiendo Vehiculo..");
        
    }
    
}

public class Automovil extends Vehiculo{
    
    private int puertas;
    
    public Automovil(String marca , int puertas){
        
        super(marca);
        this.puertas = puertas;
        
    }
    
    @Override
    public void arrancar(){
        
        //super.arrancar(); -> opcional
        System.out.println("Arrancando el Automovil...");
        
    }
    
}

public class Motocicleta extends Vehiculo{
    
    private int ruedas;
    
    public Motocicleta(String marca , int ruedas){
        
        super(marca);
        this.ruedas = ruedas;
        
    }
    
    @Override
    public void arrancar(){
        
        //super.arrancar(); -> opcional
        System.out.println("Arrancando la Motocicleta...");
        
    }
    
}


/*-----------------------------------------------------------------*/

/*INTERFAZ -> contrato que establece metodos que una clase debe implementar*/
public interface Sonido{
    
    void hacerSonido();
    
}

public class Perro implements Sonido{
    
    @Override
    public void hacerSonido(){
        
        System.out.println("Guau");
        
    }
    
}

public class Main{

    public static void main(String[] args){

        Sonido s = new Perro();
        s.hacerSonido();

    }
    
}

/*-----------------------------------------------------------------*/

/*CLASE ABSTRACTA -> clase que no puede instanciarse directamente y sirve como modelo para otras clases*/
abstract class Animal{

    public abstract void hacerSonido(); //      metodo abstracto -> metodo que se declara sin implementacion y debe ser implementado por una clase hija concreta

    public void dormir(){
        
        System.out.println("El animal esta durmiendo");
        
    }
    
}

class Perro extends Animal{

    @Override
    public void hacerSonido(){
        
        System.out.println("Guau");
        
    }
    
}

public class Main{

    public static void main(String[] args){

        Perro perro = new Perro();

        perro.hacerSonido();
        perro.dormir();

    }

}

/*-----------------------------------------------------------------*/

/*RELACIONES*/

//DEPENDENCIA -> utiliza temporalmente otra clase
public class Documento{
    
    private String nombre;
    
    public Documento(String nombre){
        
        this.nombre = nombre;
        
    }
    
    public String getNombre(){
        
        return nombre;
        
    }
    
}

public class Impresora{
    
    public void imprimir(Documento documento){
    
        System.out.println("Imprimiendo: " + documento.getNombre());
    
    }
    
}

/*
La clase Impresora depende de Documento porque lo recibe como parametro para ejecutar el metodo imprimir()
No necesita almacenarlo como atributo
*/

//AGREGACION -> tiene otra clase , pero puede existir independientemente
public class Estudiante{
    
    private String apellido;
    private String nombre;
    
    public Estudiante(String apellido , String nombre){

        this.apellido = apellido;
        this.nombre = nombre;

    }
    
}

public class Universidad{
    
    private Estudiante miEstudiante;        //      en un sistema real: Estudiante[] o List<Estudiante>

    public Universidad(Estudiante estudianteNuevo){
    
        this.miEstudiante = estudianteNuevo;
    
    }
    
}

/*
Una universidad tiene estudiantes , pero un estudiante puede existir independientemente de la universidad 
Por eso es una relacion de agregacion
*/

//COMPOSICION -> contiene otra clase como parte de su estructura
public class Habitacion{
    
    private String pieza;
    
    public Habitacion(String pieza){
        
        this.pieza = pieza;
        
    }
    
}

public class Casa{
    
    private Habitacion miHabitacion;
    
    public Casa(String nombrePieza){
        
        this.miHabitacion = new Habitacion(nombrePieza);
        
    }
    
}
/*
La casa crea sus habitaciones internamente. La habitacion forma parte de la estructura de la casa. 
Es una relacion de composicion
*/

//ASOCIACION -> dos clases se relacionan entre si
public class Paciente{
    
    private String nombre;
    
    public Paciente(String nombre){
        
        this.nombre = nombre;
    
    }
    
    public String getNombre(){
        
        return nombre;
        
    }
    
}

public class Medico{
    
    private String apellido;
    private Paciente pacienteAsignado;
    
    public Medico(String apellido){
        
        this.apellido = apellido;
        
    }

    public void asignarPaciente(Paciente paciente){
        
        this.pacienteAsignado = paciente;
        
    }
    
}
/*
Un medico puede tener asignado un paciente , pero ambos pueden existir independientemente
La relacion se establece mediante el metodo asignarPaciente()
*/

/*-----------------------------------------------------------------*/

/*POLIMORFISMO -> permite que un mismo metodo tenga diferentes comportamientos dependiendo del objeto que lo ejecuta*/
//un mismo metodo puede comportarse de distintas maneras
class Animal{

    public void hacerSonido(){
        
        System.out.println("Sonido de animal");
        
    }

}

class Perro extends Animal{

    @Override
    public void hacerSonido(){
        
        System.out.println("Guau");
        
    }
    
}

class Gato extends Animal{

    @Override
    public void hacerSonido(){
        
        System.out.println("Miau");
        
    }
    
}

public class Main{

    public static void main(String[] args){

        Animal a1 = new Perro();
        Animal a2 = new Gato();

        a1.hacerSonido();
        a2.hacerSonido();
        
    }
    
}

//lIGADURA DINAMICA -> cuando la decision de que metodo ejecutar se realiza durante la ejecucion del programa (runtime)
//java decide que implementacion ejecutar durante la ejecucion del programa , segun el objeto real
public class Animal{
    
    public void sonido(){
        
        System.out.println("Sonido Animal");
        
    }
    
}

public class Perro extends Animal{

    @Override
    public void sonido(){
        
        System.out.println("Guau");
        
    }
    
}

public class Main{

    public static void main(String[] args){

        Animal animal = new Perro();

        animal.sonido();
        
    }
    
}

/*
aunque la referencia es de tipo Animal, el objeto real es un Perro 
java determina en tiempo de ejecucion que debe ejecutar el metodo de Perro
*/

//lIGADURA ESTATICA -> cuando la decision de que metodo ejecutar se determina durante la compilacion (compile time)
//java decide que metodo ejecutar antes de ejecutar el programa
public class Calculadora{

    public int sumar(int a , int b){
        
        return a + b;
        
    }

    public double sumar(double a , double b){
        
        return a + b;
        
    }
    
}

public class Main{

    public static void main(String[] args){

        Calculadora c = new Calculadora();

        System.out.println(c.sumar(2 , 3));
        System.out.println(c.sumar(2.5 , 3.5));
        
    }
    
}

/*
java determina que version del metodo sumar() utilizar segun los tipos y la cantidad de argumentos durante la compilacion
*/

/*++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++*/

/*CODIGOS PRACTICA UNIDAD 2*/

/*POLIMORFISMO , ENLACE DINAMICO*/
public abstract class Animal{       //      clase madre
    
    public abstract void hacerSonido();
    
}

public class Perro extends Animal{      //      clase hija 1
    
    @Override
    public void hacerSonido(){
        
        System.out.println("Guau");     //      comportamiento especifico 1
        
    }
    
}

public class Gato extends Animal{      //      clase hija 2
    
    @Override
    public void hacerSonido(){
        
        System.out.println("Miau");     //      comportamiento especifico 2
        
    }
    
}

public class Main{
    
    public static void main (String[] args){
        
        Animal miAnimal;        //      variable polimorfica -> tipo estatico: Animal (tipo declarado de la referencia) -> referencia de tipo general que puede apuntar a objetos de distintas clases hijas
                                //      tipo estatico -> tipo declarado en la referencia -> se conoce en compilacion y determina que metodos se pueden invocar
                                    
        // asignaciones polimorficas -> consiste en asignar un objeto de una clase hija a una referencia de la clase padre
        // tipo dinamico -> tipo real del objeto al que apunta la referencia -> se determina en tiempo de ejecucion
        
        // asignacion polimorfica 1 (Tipo Dinamico: Perro)
        miAnimal = new Perro();
        miAnimal.hacerSonido();     //      enlace dinamico -> la implementacion del metodo se determina en tiempo de ejecucion segun el tipo real del objeto
        
        // asignacion polimorfica 2 (Tipo Dinamico: Gato)
        miAnimal = new Gato();
        miAnimal.hacerSonido();
        
    }
    
}

/*-----------------------------------------------------------------*/

/*MANEJO DE EXCEPCIONES -> evento que interrumpe el flujo normal de ejecucion del programa*/

//EXCEPCION UNCHECKED -> hereda de RuntimeException ->  no requiere ser capturada ni declarada obligatoriamente
public class Main{

    public int dividir(int a , int b) throws ArithmeticException{        //      throws -> indica que un metodo puede propagar determinadas excepciones

        if(b == 0) throw new ArithmeticException("No se puede dividir por cero");       //      throw -> permite lanzar una excepcion manualmente
        return a / b;
        
    }

    public static void main(String[] args){

        Main app = new Main();      //        instanciamos porque dividir() no es static
        
        int numero1 = 10;
        int numero2 = 0;

        try{        //      try -> contiene el codigo que puede generar una excepcion 

            int resultado = app.dividir(numero1, numero2);
            System.out.println("Resultado: " + resultado);

        } 
        catch(ArithmeticException e){       //      catch -> Captura y maneja una excepcion

            System.out.println("Error: " + e.getMessage());

        } 
        finally{        //      finally -> Bloque que se ejecuta al finalizar try-catch , independientemente de si ocurrio una excepcion

            System.out.println("Fin del programa");

        }
        
    }
    
}

//EXCEPCION UNCHECKED (sin throws ni try-catch -> compila igual , pero si falla interrumpe el programa)
public class Producto{

    private String nombre;
    private double precio;

    public Producto(String nombre , double precio){
        
        this.nombre = nombre;
        setPrecio(precio);
        
    }

    public void setPrecio(double precio){       //      no requiere throws en la firma porque IllegalArgumentException es Unchecked
        
        if(precio <= 0) throw new IllegalArgumentException("El precio debe ser mayor a cero");
        this.precio = precio;
        
    }

}

public class Main{

    public static void main(String[] args){

        Producto p1 = new Producto("Teclado" , 5000);       //      ejecuta normal

        Producto p2 = new Producto("Mouse" , -150);     //      no requiere 'try-catch' para compilar; al ejecutarse con dato invalido lanza el error y corta el programa

    }

}
//EXCEPCION CHECKED -> hereda de Exception -> debe ser capturada o declarada mediante throws
//EXCEPCION PERSONALZIADA -> permite crear nuestros propios tipos de excepciones
class EdadInvalidaException extends Exception{

    public EdadInvalidaException(String mensaje){
        
        super(mensaje);
        
    }
    
}

public class VerificarEdad{ /*o public class Main (?*/

    public void verificarEdad(int edad) throws EdadInvalidaException{ 

        if(edad < 18) throw new EdadInvalidaException("ERROR: Edad insuficiente. Menor de 18 años");

        System.out.println("Registro permitido");
        
    }

    public static void main(String[] args){

        VerificarEdad validador = new VerificarEdad();      //      instanciamos para llamar al metodo no-static

        try{

            validador.verificarEdad(16);

        } 
        catch(EdadInvalidaException e){

            System.out.println("Error: " + e.getMessage());

        } 
        finally{

            System.out.println("Fin del programa");

        }
        
    }
    
}

/*-----------------------------------------------------------------*/

/*COLECCIONES -> estructuras que permiten almacenar y manipular grupos de objetos -> su tamaño puede variar dinamicamente durante la ejecucion*/

//JCF (Java Collections Framework) -> conjunto de interfaces , clases e algoritmos que permiten almacenar , organizar y manipular objetos
import java.util.*;

public class EjemploBasicoJCF{

    public static void main(String[] args){

        //list -> mantiene orden y permite repetidos
        List<String> lista = new ArrayList<>();     //      ArrayList -> utiliza un array dinamico interno -> es excelente para acceder rapido a los elementos por su indice
        lista.add("Java");
        lista.add("Python");
        lista.add("Java");      //      se agrega igual
        System.out.println("List: " + lista);       //      [Java , Python , Java]

        //set -> no permite repetidos
        Set<String> conjunto = new HashSet<>();     //      HashSet -> usa una tabla Hash -> es muy rapido para buscar y agregar -> no garantiza ningun orden
        conjunto.add("Java");
        conjunto.add("Python");
        conjunto.add("Java");       //      ignorado por duplicado -> cuando se intenta agregar un elemento duplicado , add() devuelve false y el conjunto permanece sin cambios
        System.out.println("Set: " + conjunto);     //      [Java , Python]

        //map -> pares Clave -> Valor (claves unicas)
        Map<Integer , String> mapa = new HashMap<>();       //      HashMap -> usa una tabla Hash para encontrar los pares clave-valor rapidísimo -> sin orden aparente
        mapa.put(1 , "Unidad 1");
        mapa.put(2 , "Unidad 2");
        System.out.println("Map (clave 2): " + mapa.get(2));        //      Unidad 2
        
    }
    
}

/*ITERATOR -> objeto cursor que permite recorrer una coleccion y eliminar elementos de forma segura*/
import java.util.*;

public class EjemploIterator{

    public static void main(String[] args){

        List<String> materias = new ArrayList<>();
        materias.add("Analisis");
        materias.add("Fisica");
        materias.add("Programacion");

        Iterator<String> it = materias.iterator();      //      obtenemos el iterador de la coleccion

        while(it.hasNext()){        //      recorremos mientras haya elementos siguientes

            String materia = it.next();     //      avanza el cursor y devuelve el elemento actual

            if(materia.equals("Fisica")){
                
                it.remove();        //      elimina de forma segura (evita ConcurrentModificationException)
                
            }

        }

        System.out.println(materias);       //      [Analisis , Programacion]

    }

}

// COMPARABLE -> define el ORDEN NATURAL (por defecto) dentro de la propia clase
import java.util.*;

public class Persona implements Comparable<Persona>{

    private String nombre;
    private int edad;

    public Persona(String nombre , int edad){
        
        this.nombre = nombre;
        this.edad = edad;
        
    }

    @Override
    public int compareTo(Persona otra){         //      se implementa compareTo() con un UNICO criterio de orden por defecto (ej. por edad)
        
        return Integer.compare(this.edad , otra.edad);       //      < 0 si es menor , 0 si es igual , > 0 si es mayor
        
    }

    @Override
    public String toString(){
        
        return nombre + " (" + edad + ")";
        
    }
    
}

public class EjemploComparable{

    public static void main(String[] args){

        List<Persona> lista = new ArrayList<>();
        lista.add(new Persona("Lucas" , 25));
        lista.add(new Persona("Ana" , 20));
        lista.add(new Persona("Mateo" , 22));

        Collections.sort(lista); //     ordena usando el compareTo() definido en Persona
        System.out.println(lista);      //      [Ana (20), Mateo (22) , Lucas (25)]
        
    }
    
}

// COMPARATOR -> define criterios de orden EXTERNOS a la clase (permite multiples criterios)
import java.util.*;

public class Persona{

    private String nombre;
    private int edad;

    public Persona(String nombre , int edad){
        
        this.nombre = nombre;
        this.edad = edad;
        
    }

    public String getNombre(){
        
        return nombre; 
        
    }
    public int getEdad(){ 
        
        return edad;
        
    }

    @Override
    public String toString(){
        
        return nombre + " (" + edad + ")";
        
    }
    
}

class ComparadorPorNombre implements Comparator<Persona>{       //      clase externa que implementa Comparator para ordenar por nombre

    @Override
    public int compare(Persona p1 , Persona p2){
        
        return p1.getNombre().compareTo(p2.getNombre());        //      orden alfabetico
        
    }
    
}

public class EjemploComparator{

    public static void main(String[] args){

        List<Persona> lista = new ArrayList<>();
        lista.add(new Persona("Lucas", 25));
        lista.add(new Persona("Ana", 20));
        lista.add(new Persona("Mateo", 22));

        // se le pasa el comparador externo como segundo argumento
        Collections.sort(lista , new ComparadorPorNombre());
        System.out.println(lista);      //      [Ana (20) , Lucas (25) , Mateo (22)]
        
    }
    
}

/*++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++*/

/*CODIGOS PRACTICA UNIDAD 3*/

/*PROGRAMACION DIRIGIDA POR EVENTOS -> el flujo no es lineal: el programa espera eventos y reacciona cuando ocurre un suceso*/
import javax.swing.*;
import java.awt.event.*;

public class EjemploEventos{

    public static void main(String[] args){

        JFrame ventana = new JFrame("Prueba de Evento");
        ventana.setSize(300 , 150);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);     //      cerrar la ventana -> indicando que se debe finalizar por completo la ejecucion del programa

        JButton boton = new JButton("Hacer clic");      //      emisor (Event Source) -> componente que genera el evento
        boton.addActionListener(new ActionListener(){       //      listener -> objeto que escucha los eventos del boton
            
            //      manejador: Event Handler -> codigo que responde al evento
            @Override
            public void actionPerformed(ActionEvent e){     //      evento: ActionEvent e -> objeto que representa el suceso
                
                System.out.println("Evento detectado! Se hizo clic en el boton");

            }

        });

        ventana.add(boton);
        ventana.setVisible(true);       //      la ventana queda visible y espera acciones del usuario.
        

    }

}

/*funcionamiento:
    1. el usuario hace clic sobre el boton
    2. el boton genera un evento (ActionEvent)
    3. el ActionListener detecta ese evento
    4. se ejecuta actionPerformed() , que contiene el codigo de respuesta
*/

/*-----------------------------------------------------------------*/

/*CONTENEDROES , COMPONENTES y LAYAOUT MANAGERS*/
import javax.swing.*;
import java.awt.*;

public class EjemploGUI{

    public static void main(String[] args){ 

        // contenedores -> elementos que permiten agrupar y organizar componentes
        // contenedor principal 
        JFrame ventana = new JFrame("Mi primera GUI");
        ventana.setSize(300 , 200);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ventana.setLayout(new FlowLayout());        //      layaout manager -> administradores que determinan la distribucion y posicionamiento de los componentes dentro de un contenedor
                                                    //      FlowLayout -> organiza de izquierda a derecha
                                                    
        // componentes -> elementos graficos que forman la interfaz y permiten la interaccion con el usuario
        JLabel etiqueta = new JLabel("Ingrese su nombre:");
        JTextField campo = new JTextField(10);
        JButton boton = new JButton("Aceptar");

        // contenedor secundario
        JPanel panel = new JPanel();
        panel.add(etiqueta);
        panel.add(campo);
        panel.add(boton);

        ventana.add(panel);     //      agregamos el panel a la ventana
        ventana.setVisible(true);

    }

}

/*
RECORDAR:
    - JFrame contiene un JPanel
    - JPanel contiene componentes como JButton, JLabel y JTextField
    - FlowLayout , BorderLayout y GridLayout determinan como se distribuyen esos componentes
*/

/*-----------------------------------------------------------------*/

/*MODELO DE DELEGACION DE EVENTOS -> se llama "de delegacion" porque el componente (Emisor) no procesa el evento , sino que delega esa responsabilidad en un objeto externo especializado (Listener)*/

import javax.swing.*;
import java.awt.*;      //      necesario para FlowLayout
import java.awt.event.*;//      paquete heredado de AWT con los Listeners y Eventos

class Manejador implements ActionListener{      //      escucha (listener) -> interfaz que detecta eventos de accion

    // manejador (Event Handler) -> metodo que se ejecuta automaticamente como respuesta
    public void actionPerformed(ActionEvent e){     // evento (ActionEvent e) -> objeto que encapsula la informacion de lo que ocurrio

        String comando = e.getActionCommand();      //      e.getActionCommand() -> devuelve el texto visible del boton ("Aceptar" o "Cancelar")
                                                    //      (otra opcion es e.getSource() , que devuelve la referencia al objeto boton exacto)

        if(comando.equals("Aceptar")){

            System.out.println("Presionaste Aceptar");

        } 
        else if(comando.equals("Cancelar")){

            System.out.println("Presionaste Cancelar");

        }

    }

}

public class EjemploDelegacion{

    public static void main(String[] args){

        JFrame ventana = new JFrame("Delegacion de Eventos");
        ventana.setSize(300 , 150);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(new FlowLayout());

        JButton btnAceptar = new JButton("Aceptar");
        JButton btnCancelar = new JButton("Cancelar");

        Manejador escucha = new Manejador();        //      creamos el Listener

        // emisores (Event Sources) -> componentes graficos exactos donde ocurre la accion -> vinculamos el Listener a los botones
        btnAceptar.addActionListener(escucha);
        btnCancelar.addActionListener(escucha);

        ventana.add(btnAceptar);
        ventana.add(btnCancelar);

        ventana.setVisible(true);

    }

}


//CLASE ADAPTADOR -> clase abstracta que implementa una interfaz Listener dejando todos sus metodos vacios
// ventaja: permite heredar (extends) y sobreescribir solo el metodo que nos interesa , sin escribir los 7 de WindowListener
import javax.swing.*;
import java.awt.event.*;

public class EjemploAdapter{

    public static void main(String[] args){

        JFrame ventana = new JFrame("Ejemplo Adapter");

        ventana.setSize(300 , 200);

        ventana.addWindowListener(new WindowAdapter(){      //      usamos WindowAdapter (mediante clase anonima) en lugar de implementar los 7 metodos de WindowListener 

            @Override
            public void windowClosing(WindowEvent e){       //      solo sobreescribimos el cierre de ventana

                System.out.println("Cerrando ventana");
                System.exit(0);     //      finaliza el programa por completo

            }

        });

        ventana.setVisible(true);

    }

}

/*
por que se llama modelo de delegacion? -> porque el emisor delega el tratamiento del evento en un Listener
que hace addActionListener()? -> registra un Listener en un componente
que hace actionPerformed()? -> ejecuta la respuesta al evento de accion
para que sirve getSource()? -> devuelve el objeto que origino el evento
para que sirve getActionCommand()? -> devuelve el comando asociado a la accion
que ventaja tiene un Adapter? -> evita implementar metodos de Listener que no necesitamos

RECORDAR:
    - getActionCommand() -> devuelve un String (el texto del boton)
    - getSource() -> devuelve un Object (la referencia al componente)
*/

/*-----------------------------------------------------------------*/

/*CLASIFICACION DE CLASES INTERNAS*/
public class Externa{

    private static int datoStatic = 10;
    private int datoInstancia = 20;

    //clase anidada static -> no necesita una instancia de Externa -> accede directamente a miembros static -> para acceder a miembros de instancia necesita una referencia a Externa
    public static class InternaStatic{
        
        public void ver(){
            
            System.out.println(datoStatic); // OK (datoInstancia daria error)
            
        }
        
    }

    //interna miembro (no static) -> vive dentro de una instancia de Externa -> ve todos sus atributos (incluso private)
    public class InternaMiembro{
        
        public void ver(){
            
            System.out.println(datoStatic + " y " + datoInstancia); // OK
            
        }
        
    }

    public void ejecutar(){
        
        final int datoLocal = 50;       //      debe ser final (o efectivamente final)

        class InternaLocal{     //      interna local -> declarada dentro de un metodo, sin modificadores (public/private)
            
            public void ver(){
                
                System.out.println(datoInstancia + " y " + datoLocal);
                
            }
            
        }
        
        InternaLocal loc = new InternaLocal();
        loc.ver();
        
    }

    public static void main(String[] args){
        
        // Instanciacion de InternaStatic (sin objeto Externa)
        Externa.InternaStatic s = new Externa.InternaStatic();

        // Instanciacion de InternaMiembro (requiere primero objeto Externa)
        Externa ext = new Externa();
        Externa.InternaMiembro m = ext.new InternaMiembro();
        
    }
    
}

//CLASE ANONIMA y EXPRESION LAMBDA 
import javax.swing.*;
import java.awt.event.*;

public class EjemploAnonimaYLambda {

    public static void main(String[] args) {

        JButton btn1 = new JButton("Con Clase Anonima");
        JButton btn2 = new JButton("Con Lambda");

        btn1.addActionListener(new ActionListener(){        //      clase anonima -> crea una clase sin nombre e instancia un objeto de esa clase -> un solo paso con 'new Interfaz() { ... }'
            
            @Override
            public void actionPerformed(ActionEvent e){
                
                System.out.println("Clic en btn1");
                
            }
            
        });

        btn2.addActionListener(e -> System.out.println("Clic en btn2"));        //      expresion lambda -> reemplaza a la clase anonima porque ActionListener tiene 1 solo metodo abstracto -> proporciona una implementacion de una interfaz funcional , es decir , una interfaz que tiene un unico metodo abstracto
        
    }
    
}

/*++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++*/

/*CODIGOS PRACTICA UNIDAD 4*/

{-CONCEPTOS BASE Y EVALUACION PEREZOSA-}
-- TRANSPARENCIA REFERENCIAL -> misma entrada = siempre misma salida , sin efectos secundarios
suma :: Int -> Int -> Int
suma x y = x + y
-- llamar a 'suma 2 3' siempre da 5; no existen variables globales que alteren el resultado

-- EVALUACION PEREZOSA (Lazy Evaluation) -> solo evalua lo estrictamente necesario
-- permite estructuras infinitas: [1..] no colapsa porque 'take 5' frena al conseguir 5 elementos
primerosCincoPares :: [Int]
primerosCincoPares = take 5 [ x | x <- [1..] , even x ]     --        resultado: [2 , 4 , 6 , 8 , 10]

-- evita calculos o errores en argumentos que no se usan (en evaluacion ansiosa explotaria)
ignorarSegundo :: Int -> Int -> Int
ignorarSegundo x y = x + 10
-- ignorarSegundo 5 (div 1 0) ==> 15 (no lanza error porque 'y' nunca se evalua)

/*-----------------------------------------------------------------*/

{-TIPOS PROPIOS: 'type', 'data' Y RECORD SYNTAX-}
-- 'type' -> crea un sinonimo/alias de un tipo existente (no crea un tipo nuevo)
type Radio  = Float
type Base   = Float
type Altura = Float

-- 'data' (Forma 1: Estandar / Tipo Suma) -> crea un tipo NUEVO con sus constructores
-- 'deriving (Show , Eq)' genera automaticamente impresion por consola y comparacion con (==)
data Figura = Circulo Radio | Rectangulo Base Altura
    deriving (Show , Eq)

-- Desventaja de 'data' estandar: hay que escribir funciones a mano con comodines '_' para leer campos
area :: Figura -> Float
area (Circulo r) = pi * r * r
area (Rectangulo b h) = b * h

-- 'data' (Forma 2: Record Syntax) -> nombra cada campo y AUTOGENERA getters
data Alumno = Alumno{

    legajo :: Int ,     --      Haskell crea automaticamente: legajo :: Alumno -> Int
    nombre :: String ,      --      nombre :: Alumno -> String
    promedio :: Float       --      promedio :: Alumno -> Float

}deriving (Show , Eq)

-- Instanciacion (al nombrar los campos , se pueden pasar en cualquier orden)
alumno1 :: Alumno
alumno1 = Alumno { legajo = 1045 , nombre = "Alejo" , promedio = 8.5 }

--  uso de los getters automaticos
estaPromocionado :: Alumno -> Bool
estaPromocionado a = promedio a >= 7.0                  -- estaPromocionado alumno1 ==> True

-- "Actualizacion" inmutable (NO modifica 'alumno1'; devuelve una COPIA nueva con ese campo cambiado)
subirNota :: Alumno -> Float -> Alumno
subirNota a nuevaNota = a { promedio = nuevaNota }

/*-----------------------------------------------------------------*/

{-CREACION DE OPERADORES PROPIOS-}
-- se definen como funciones de 2 argumentos usando simbolos entre parentesis
-- se puede indicar asociatividad (infixl = izq , infixr = der , infix = sin) y prioridad (0 a 9)
infix 4 ~=
(~=) :: Float -> Float -> Bool
x ~= y = abs (x - y) < 0.0001
-- uso infijo:  3.00001 ~= 3.0 ==>  True
-- uso prefijo: (~=) 3.00001 3.0 ==>  True

/*-----------------------------------------------------------------*/

{-LISTAS POR COMPRENSION-}
-- Sintaxis: [ expresion | generador , condicion/predicado ]
doblesDePares :: [Int]
doblesDePares = [ x * 2 | x <- [1..10] , even x ]       --      resultado: [4 , 8 , 12 , 16 , 20]

/*-----------------------------------------------------------------*/

{-GUARDAS Y DEFINICIONES LOCALES ('where' vs 'let ... in')-}

-- GUARDAS (|) -> evaluan condiciones booleanas de arriba hacia abajo ('otherwise' equivale a True)
signo :: Int -> Int
signo x
    | x < 0     = -1
    | x == 0    = 0
    | otherwise = 1

-- 'where' -> clausula sintactica al final de la funcion (visible en todas sus guardas)
estadoAlumno :: Float -> Float -> String
estadoAlumno n1 n2
    | prom >= 7 = "Promocionado"
    | prom >= 4 = "Regular"
    | otherwise = "Libre"
    where prom = (n1 + n2) / 2

-- 'let ... in' -> es una EXPRESION completa (devuelve un valor y puede ir en cualquier lado)
areaCilindro :: Float -> Float -> Float
areaCilindro r h =
    let areaBase    = pi * r ^ 2
        areaLateral = 2 * pi * r * h
    in  2 * areaBase + areaLateral

/*-----------------------------------------------------------------*/

{-RECURSIVIDAD Y PATTERN MATCHING-}
-- No hay bucles (for/while) ni variables mutables; el caso base SIEMPRE va primero
sumarLista :: [Int] -> Int
sumarLista []     = 0                  -- Patron de lista vacia (caso base)
sumarLista (x:xs) = x + sumarLista xs  -- Constructor (:): separa cabeza 'x' y cola 'xs'

/*-----------------------------------------------------------------*/

{-EXPRESION LAMBDA , CURRIFICACION Y SECCIONES-}
-- EXPRESION LAMBDA (\) -> funcion anonima definida "al vuelo"
transformar :: [Int] -> [Int]
transformar xs = map (\x -> x * 2 + 1) xs               -- [1, 2, 3] ==> [3, 5, 7]

-- CURRIFICACION -> toda funcion toma 1 argumento y devuelve otra funcion
-- Firma real: Int -> (Int -> Int)
sumar :: Int -> Int -> Int
sumar x y = x + y

-- APLICACION PARCIAL -> pasamos menos argumentos de los que pide y obtenemos una funcion nueva
sumarCinco :: Int -> Int
sumarCinco = sumar 5        --      sumarCinco 3 ==> 8

-- SECCIONES -> aplicacion parcial exclusiva para operadores binarios (entre parentesis)
dividirDiezEntre = (10 /)       --      Seccion izquierda: \x -> 10 / x  ( (10/) 2 ==> 5.0 )
dividirPorDos = (/ 2)       --      Seccion derecha: \x -> x / 2   ( (/2) 10 ==> 5.0 )
mayoresA5 = filter (> 5)        --     Equivale a: filter (\x -> x > 5)
agregarCero = map (0 :)     --      Equivale a: map (\xs -> 0 : xs)
-- TRAMPA DE EXAMEN: (-1) NO es una seccion de resta (es el numero -1); se usa (subtract 1)

/*-----------------------------------------------------------------*/

{-FUNCIONES DE ORDEN SUPERIOR (reciben o devuelven funciones)-}
-- map :: (a -> b) -> [a] -> [b] -> transforma cada elemento
duplicarLista :: [Int] -> [Int]
duplicarLista = map (*2)

-- filter :: (a -> Bool) -> [a] -> [a] -> deja solo los que cumplen la condicion
soloPares :: [Int] -> [Int]
soloPares = filter even

-- composicion (.) :: (b -> c) -> (a -> b) -> a -> c -> encadena de derecha a izquierda
longitudEsPar :: String -> Bool
longitudEsPar = even . length       --      primero calcula 'length', y al resultado le aplica 'even'

-- plegado / reduccion -> reduce una lista a un unico valor usando un acumulador
sumarTodo :: [Int] -> Int
sumarTodo = foldr (+) 0         -- foldr agrupa a derecha: 1 + (2 + (3 + 0))
                                -- foldl agrupa a izquierda: ((0 + 1) + 2) + 3

/*-----------------------------------------------------------------*/

{-POLIMORFISMO PARAMETRICO Y AD-HOC (Typeclasses)-}
-- POLIMORFISMO PARAMETRICO -> funciona igual para CUALQUIER tipo 'a' sin restricciones
longitud :: [a] -> Int
longitud [] = 0
longitud (_:xs) = 1 + longitud xs       --      '_' (subrayado) ignora el valor de la cabeza

invertirPar :: (a, b) -> (b, a)
invertirPar (x, y) = (y, x)

-- POLIMORFISMO AD-HOC -> restringe la variable de tipo con '=>' exigiendo una Typeclass
sonIguales :: Eq a => a -> a -> Bool        --      Eq: habilita == y /=
sonIguales x y = x == y

mayor :: Ord a => a -> a -> a       --      Ord: habilita <, >, <=, >=
mayor x y
    | x >= y    = x
    | otherwise = y

cuadrado :: Num a => a -> a     --      Num: habilita +, -, *
cuadrado x = x * x

{-
RECORDAR:
    - String es un sinonimo de [Char] (lista de caracteres)
    - Tuplas: tamaño fijo y tipos distintos (fst y snd solo andan en pares). Listas: tamaño variable y mismo tipo
    - Operador a funcion prefija: (+) 3 4  |  Funcion a operador infijo: 10 `div` 2
    - Otras Typeclasses clave: Show (convertir a String con 'show'), Read (parsear desde String)
-}