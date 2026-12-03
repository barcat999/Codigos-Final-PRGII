/*Programar contra Interfaz y Clases Wrapper*/
//      variable declarada con la INTERFAZ (TAD) e instanciada con la CLASE CONCRETA
List<Integer> numeros = new ArrayList<>();      //      usa Integer (Wrapper) , no int (primitivo)
numeros.add(10);        //      autoboxing automático de int a Integer

numeros = new LinkedList<>();       //      bajo acoplamiento: puedo cambiar la implementación sin romper el resto del código

/*----------------------------------------------------------------------------------------------------------*/

/*Comparativa rápida: List vs Set vs Map*/
//      1. LIST: Mantiene orden de inserción y PERMITE duplicados
List<String> lista = new ArrayList<>();
lista.add("Ana");
lista.add("Ana"); // size() == 2

//      2. SET: NO permite duplicados (HashSet = sin orden O(1) | TreeSet = ordenado O(log n))
Set<String> conjunto = new TreeSet<>();
conjunto.add("Zoe");
conjunto.add("Ana");
conjunto.add("Ana"); // Ignorado -> imprime ["Ana" , "Zoe"]

//      3. MAP: Pares Clave -> Valor (claves únicas; si se repite clave , pisa el valor)
Map<Integer, String> mapa = new HashMap<>();
mapa.put(100, "Ana");
mapa.put(100, "Luis");      //      sobrescribe "Ana" -> mapa.get(100) devuelve "Luis"

/*----------------------------------------------------------------------------------------------------------*/

/*Recorrido y borrado seguro (Iterator)*/
List<String> materias = new ArrayList<>(List.of("POO" , "EDyA" , "SO"));

Iterator<String> it = materias.iterator();
while(it.hasNext()){

    String actual = it.next();      //      llamar a next() UNA SOLA VEZ por vuelta
    
    if(actual.equals("EDyA")){
    
        it.remove();        //      unica forma segura de borrar sin lanzar ConcurrentModificationException
    
    }

}

/*----------------------------------------------------------------------------------------------------------*/

/*Contrato equals() y hashCode() (para HashSet / HashMap)*/
public class Alumno{

    private int dni;

    public Alumno(int dni){ 
        
        this.dni = dni; 
    
    }

    @Override
    public boolean equals(Object o){

        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        
        Alumno otro = (Alumno) o;
        return this.dni == otro.dni;
    
    }

    @Override
    public int hashCode(){

        return Objects.hash(dni);       //      mismo DNI -> mismo hash (obligatorio)

    }

}

//      en el main:
Set<Alumno> inscriptos = new HashSet<>();
inscriptos.add(new Alumno(40123456));
inscriptos.add(new Alumno(40123456));       //      no lo agrega -> size() == 1

/*----------------------------------------------------------------------------------------------------------*/

/*Ordenamiento: Comparable (Natural) vs Comparator (Externo)*/
//      A. COMPARABLE: orden por defecto definido DENTRO de la clase
public class Persona implements Comparable<Persona>{

    private String nombre;
    private int edad;

    public Persona(String nombre , int edad){

        this.nombre = nombre;
        this.edad = edad;

    }

    public int getEdad(){ 
        
        return edad; 
    
    }

    @Override
    public int compareTo(Persona otra){

        return this.nombre.compareTo(otra.nombre);      //      orden natural: alfabetico

    }

}

//      en el main:
List<Persona> gente = new ArrayList<>();
gente.add(new Persona("Beto" , 25));
gente.add(new Persona("Ana" , 30));

Collections.sort(gente);        //      usa compareTo() -> [Ana , Beto]

//      B. COMPARATOR: criterio alternativo EXTERNO sin modificar la clase Persona
Comparator<Persona> porEdad = (p1 , p2) -> Integer.compare(p1.getEdad() , p2.getEdad());
gente.sort(porEdad);        //      ordena por edad -> [Beto (25) , Ana (30)]