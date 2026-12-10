**A- "Arranque explicando los pilares de la POO, diferencie encapsulamiento de ocultamiento, y escriba en el pizarrón un ejemplo breve donde se vea herencia junto con ligadura temprana y ligadura tardía"**





\- los pilares de la POO son:

1\. abstracción -> características de un objeto -> que hace? -> definir clases

2\. encapsulamiento -> unir los datos y los comportamientos, es decir, las características y los metodos

3\. herencia -> una subclase llamada hija hereda los atributos y metodos de una clase principal llamada padre, bajo una relación "es-un". con el fin de reutilizar código

4\. polimorfismo -> es la capacidad que tienen diferentes clases de objetos para responder a un mismo protocolo de mensajes



\- la diferencia del encapsulamiento de ocultamiento es que el primero como dije anteriormente une los datos y métodos/comportamientos. en cambio el ocultamiento restringe los datos por asi decirlo de forma privada usando el modificador de acceso private para que otras clases o el código exterior no modifique o hagan mal uso de los datos. cumpliendo que sea vea como una caja negra



\-ejemplo código



abstract class Animal{

&#x20;   

&#x20;   public abstract void sonido(); // 1. LIGADURA TARDÍA (Sobreescritura): se resuelve en EJECUCIÓN según el objeto real



&#x20;   public void comer(){ // 2. LIGADURA TEMPRANA (Sobrecarga): se resuelve en COMPILACIÓN según los parámetros

&#x20;       

&#x20;       System.out.println("Comiendo alimento genérico");

&#x20;       

&#x20;   }



&#x20;   public void comer(String comida){

&#x20;   

&#x20;       System.out.println("Comiendo " + comida);

&#x20;   

&#x20;   }

&#x20;   

}



class Perro extends Animal{

&#x20;   

&#x20;   @Override

&#x20;   public void sonido(){

&#x20;   

&#x20;       System.out.println("Guau!");



&#x20;   }

&#x20;   

}



class Gato extends Animal{

&#x20;   

&#x20;   @Override

&#x20;   public void sonido() {

&#x20;   

&#x20;       System.out.println("Miau!");

&#x20;       

&#x20;   }



}



public class Main{

&#x20;   

&#x20;   public static void main(String\[] args){

&#x20;       

&#x20;       Animal mascota = new Perro(); // Upcasting: referencia tipo Animal, objeto real Perro



&#x20;       // LIGADURA TARDÍA: el compilador ve 'Animal', pero la JVM ejecuta Perro.sonido()

&#x20;       mascota.sonido(); // Imprime: "Guau!"



&#x20;       // LIGADURA TEMPRANA: el compilador ya sabe qué método elegir por los argumentos

&#x20;       mascota.comer(); // Imprime: "Comiendo alimento genérico"

&#x20;       mascota.comer("croquetas");  // Imprime: "Comiendo croquetas"

&#x20;   

&#x20;   }

&#x20;   

}



**B- Pregunta de tribunal A: Si agregamos private String nombre; en abstract class Animal, ¿tiene sentido escribir un constructor en esa clase abstracta si no se puede hacer new Animal()?**

si, si tiene sentido. las subclases sí los invocan como primera instrucción mediante super(NOMBRE). como el atributo nombre es private en Animal, la subclase no puede asignarlo directamente por ocultamiento, así que delegar su inicialización al constructor padre reutiliza código y respeta el encapsulamiento



**C- Pregunta de tribunal B: Si Perro tiene un método propio moverCola() que no está en Animal, ¿qué pasa si intento llamarlo sobre Animal mascota = new Perro() y cómo se resuelve?**

\- el código no compilaría dando error. se resuvelve aplicando Downcasting:

Animal mascota = new Perro();



// mascota.moverCola();		//		error: Animal no tiene moverCola()



if(mascota instanceof Perro){		//		solucion: verificar el tipo real en memoria y hacer downcasting



&#x20;   ((Perro) mascota).moverCola();		//		oguardarlo en: Perro p = (Perro) mascota;



}



**D- "Explique los 4 tipos de relaciones entre clases (Dependencia, Asociación, Agregación y Composición) ordenándolas de menor a mayor acoplamiento, y escriba un ejemplo breve en Java donde se note claramente la diferencia entre Agregación y Composición."**



1\. Dependencia -> es la relación mas débil -> se simboliza con flechas punteadas -> se instancia temporalmente dentro de un meotodo o se la recibe como parametro

2\. Asociación -> se simboliza con una linea continua o flecha -> sus objetos se conocen , interactan y colaboran sin depender uno del otro para existir

3\. Agregación -> se representa con un rombo blanco (hueco) -> el tiempo de vida del objeto invitado es independiente. si el contenedot se desruye el contenido seguira existiendo

4\. Composición -> se representa con un rombo negro -> al contrario de la agregacion que el contenido es independietnte del contenedor. acá es al reves, el contenido es dependiente del contenedor. si este ultimo se destruye todas sus partes tambien



\- ejmplo de agregacion:

public class Estudiante{



&#x20;   private String apellido;

&#x20;   private String nombre;



&#x20;   public Estudiante(String apellido , String nombre){



&#x20;       this.apellido = apellido;

&#x20;       this.nombre = nombre;



&#x20;   }



}



public class Universidad{

&#x20;   

&#x20;   private Estudiante miEstudiante;        



&#x20;   public Universidad(Estudiante estudianteNuevo){

&#x20;   

&#x20;       this.miEstudiante = estudianteNuevo;

&#x20;   

&#x20;   }

&#x20;   

}



\- ejmplo de composicion:



public class Habitacion{

&#x20;   

&#x20;   private String pieza;



&#x20;   public Habitacion(String pieza){

&#x20;   

&#x20;       this.pieza = pieza;

&#x20;       

&#x20;   }

&#x20;   

}



public class Casa{



&#x20;   private Habitacion miHabitacion;



&#x20;   public Casa(String nombrePieza){



&#x20;       this.miHabitacion = new Habitacion(nombrePieza);        



&#x20;   }



}



**E- "En diseño orientado a objetos hablamos todo el tiempo de modularidad, alta cohesión y bajo acoplamiento. ¿Qué significa cada uno de esos conceptos, por qué son deseables en un sistema y cómo nos ayudan las interfaces a lograr un bajo acoplamiento?"**



1\. modularidad -> consiste en dividir un sistema complejo en partes independientes y manejables (clases y paquetes) usando el principio de divide y vencerás

2\. alta cohesión -> busca que cada clase tenga una única responsab	ilidad bien definida (que haga una sola cosa y la haga bien)

3\. bajo acoplamiento -> que tan relacionado estan cada modulo. a menor relacion entre ellas mas facil es el codigo de mantener

\- estos 3 conceptos son deseables porque facilitan el mantenimiento, permiten extender funcionalidades sin romper el resto del sistema y posibilitan que varios programadores trabajen en paralelo

\- las interfaces ayudan mediante la abstracción y contrato. son clave para el bajo acoplamiento porque separan el qué del cómo

