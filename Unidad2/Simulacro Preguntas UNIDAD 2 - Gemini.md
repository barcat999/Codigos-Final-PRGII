**A- "Explique cómo está organizado el Java Collections Framework (diferenciando las interfaces principales List, Set y Map), compare dos implementaciones concretas (por ejemplo, ArrayList frente a LinkedList, o HashSet frente a TreeSet), y escriba un código breve en el pizarrón que muestre cómo recorrer una colección y eliminar elementos de forma segura sin que falle en tiempo de ejecución."**



\- el JCF es el conjunto de interfaces, clases y algoritmos del paquete java.util que permite almacenar, buscar, ordenar y manipular grupos de objetos de forma estándar y dinámica en Java. las interfaces definen qué operaciones debe cumplir cada estructura como Collection , List , Set y Map

&#x09;1. List -> es una coleccion secuencial -> sí admite elementos repetidos -> mantiene el orden de inserción y permite acceso posicional por índice

&#x09;2. Set -> es una coleccion -> no admite elementos repetidos -> no garantiza orden

&#x09;3. Map -> no es una coleccion pero pertenece al JCF -> almacena los datos en formato de pares clave-valor -> las claves no se repiten, pero los valores sí pueden repetirse



\- ArrayList -> utiliza un array dinámico interno -> es excelente para acceder rápido a los elementos por su índice

\- LinkedList -> utiliza una lista doblemente enlazada -> ideal para ir insertando/borrando muchos elementos en el medio de la lista constantemente



\-codigo ejemplo:



import java.util.\*;



public class Ejemplo{



&#x20;   public static void main(String\[] args){



&#x20;       List<Integer> numeros = new ArrayList<>(Arrays.asList(1 , 2 , 3 , 4 , 5));



&#x20;       Iterator<Integer> it = numeros.iterator();



&#x20;       while(it.hasNext()){



&#x20;           Integer n = it.next();



&#x20;           if(n % 2 == 0){



&#x20;               it.remove();



&#x20;           }



&#x20;       }



&#x20;   }



}



**B- "¿Qué diferencia hay entre ordenar una colección con Comparable frente a Comparator, y qué se necesita para que un HashSet detecte objetos propios duplicados?"**



\- Comparable -> orden natural -> se usa cuando la clase tiene un criterio de ordenamiento obvio y principal 

\- Comparator -> ordenes alternativos -> se usa si la clase ya tiene un orden natural , pero necesitamos ordenarla por otro criterio distinto

\- HashSet -> hay que sobreescribir equals() y hashCode() usando ese mismo atributo clave -> si dos objetos son iguales por equals() , deben devolver el mismo hashCode()



**C- "Explique la jerarquía de excepciones en Java (Throwable, Error, Exception y RuntimeException), diferencie excepciones Checked de Unchecked, y explique qué rol cumple el bloque finally frente a try-with-resources."**



1\. Throwable -> clase raíz de todo lo que puede lanzarse o capturarse

2\. Error -> representa fallos graves a nivel de sistema o de la JVM -> no se capturan ni se manejan

3\. Exception -> también conocidas como explicitas o checked -> subclases de Exception que no heredan de RuntimeException -> el compilador te obliga a capturarlas con try-catch o declararlas con throws 

4\. RuntimeException -> conocidas como implícitas o unchecked -> derivan de RuntimeException -> se deben a errores de logica y no exigen manejo obligatorio en tiempo de compilación

5\. finally -> asociado a try-catch que se ejecuta siempre (haya o no excepción) 

6\. try-with-resources -> cierra automáticamente los recursos al finalizar el bloque , evitando fugas de memoria



**D- "Nombre qué significa cada letra del acrónimo S.O.L.I.D. en diseño orientado a objetos y explique con un ejemplo conceptual breve el Principio de Abierto/Cerrado (O) y el de Inversión de Dependencias (D).**



1\. S (Responsabilidad Única) -> una clase debe tener una sola responsabilidad

2\. O (Abierto/Cerrado) -> las entidades deben estar abiertas para su extension pero cerradas para su modificacion

3\. L (Sustitución de Liskov) -> los objetos de una clase hija deben poder reemplazar a los objetos de su clase madre sin que el programa se rompa

4\. I (Segregación de Interfaces) -> muchas interfaces específicas para cada cliente

5\. D (Inversión de Dependencias) -> se depende de las abstracciones no de las implementaciones 



**E- "¿Qué diferencia hay entre throw y throws, en qué orden deben ir múltiples bloques catch y cómo se crea una excepción personalizada en Java?"**



1\. throw -> se usa la palabra throw seguida de un new para crear y disparar una excepción de forma manual 

2\. throws -> se coloca en la declaración del método para avisar que ese método es capaz de generar una excepción 

3\. Orden de los catch -> deben ir siempre de la excepción más específica a la más general (de hija a padre)

4\. Excepcion personalizada -> nuestra nueva clase debe heredar (extends) de la clase Exception existente , y utilizar super(mensaje) en su constructor para pasarle el texto del error



**F- "¿Qué son los Generics (<T>) en Java, qué dos ventajas principales aportan al usar colecciones y por qué tenemos que usar Clases Wrapper (Integer, Double) en lugar de tipos primitivos (int, double) dentro de una colección?"**



1. <T> -> permiten escribir clases, interfaces y métodos que funcionan con distintos tipos de datos manteniendo la seguridad de tipos en tiempo de compilación -> tipos parametrizados que permiten definir clases , interfaces o métodos que operan sobre un tipo de dato especificado recién al momento de instanciarlos
2. Ventajas -> seguridad de tipos en tiempo de compilación (evita ClassCastException) y eliminación de casteos explícitos
3. Wrapper -> los Generics en Java solo admiten tipos por referencia (objetos) -> los tipos primitivos no heredan de Object , para resolverlo se usan las clases envoltorio o wrapper: autoboxing que convierte automaticamente de un primitivo a su objeto Wrapper y unboxing que convierte automaticamente el objeto Wrapper de vuelta a primitivo



**G- "¿Qué es el polimorfismo y qué tres conceptos fundamentales interactúan para que funcione en Java (asignación polimórfica, tipo estático vs. dinámico y enlace dinámico)?"**



1. polimorfismo -> capacidad que tienen distintos objetos de responder de manera diferente a un mismo mensaje
2. variable y asignación polimórfica:

&#x09;- variable polimórfica -> referencia capaz de apuntar a objetos de distintos tipos compatibles

&#x09;- asignación polimórfica -> asignar una instancia de una clase hija a una referencia de tipo padre o interfaz  

3\. tipo estatico vs tipo dinamico:

&#x09;- tipo estatico -> el tipo con el que se declara la variable -> se evalúa en compilación y define qué métodos se le pueden invocar a esa variable

&#x09;- tipo dinamico -> la clase real del objeto creado en memoria -> se determina en ejecución

&#x09;- codigo ejmplo:

public abstract class Animal{ // 1. CLASE MADRE



&#x20;   public abstract void hacerSonido();



}



public class Perro extends Animal{ // 2. CLASES HIJAS



&#x20;   @Override

&#x20;   public void hacerSonido(){

&#x20;   

&#x20;       System.out.println("Guau"); // Comportamiento específico 1

&#x20;   

&#x20;   }

&#x20;   

}



public class Gato extends Animal{



&#x20;   @Override

&#x20;   public void hacerSonido(){



&#x20;       System.out.println("Miau"); // Comportamiento específico 2



&#x20;   }



}



public class Main{ // 3. USO POLIMÓRFICO



&#x20;   public static void main(String\[] args){

&#x20;   

&#x20;       Animal miAnimal; // Variable polimórfica (Tipo Estático: Animal) 



&#x20;       // Asignación polimórfica 1 (Tipo Dinámico: Perro)

&#x20;       miAnimal = new Perro(); 

&#x20;       miAnimal.hacerSonido(); // Por enlace dinámico imprime "Guau"



&#x20;       // Asignación polimórfica 2 (Tipo Dinámico: Gato)

&#x20;       miAnimal = new Gato();

&#x20;       miAnimal.hacerSonido(); // Por enlace dinámico imprime "Miau"

&#x20;       

&#x20;   }

&#x20;   

}



4\. Enlace Dinámico:

&#x09;- Vinculación temprana (estática) -> se resuelve en compilación (métodos normales, sobrecargados, static, private o final)

&#x09;- Vinculación tardía (dinámica) -> se resuelve en ejecución según el tipo dinámico (objeto real) y no el estático, permitiendo ejecutar el método redefinido de la clase hija

