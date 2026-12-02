/*EJEMPLO DE DEPENDENCIA*/
public class Documento{
    private String nombre;

    public Documento(String nombre){
        
        this.nombre = nombre;
    
    }

    public String getNombre(){

        return this.nombre;

    }

}

public class Impresora{
    
    public void imprimir(Documento documento){
    
        System.out.println("Imprimiendo: " + documento.getNombre());
    
    }
    
}

/*EJEMPLO DE AGREGACION*/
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

/*EJEMPLO DE COMPOSICION (1 a 1)*/
public class Habitacion{
    
    private String pieza;

    public Habitacion(String pieza){
    
        this.pieza = pieza;
        
    }
    
}

public class Casa{

    private Habitacion miHabitacion;

    public Casa(String nombrePieza){

        this.miHabitacion = new Habitacion(nombrePieza);        //      nace adentro: su ciclo de vida depende de Casa

    }

}

/*EJEMPLO DE COMPOSICIÓN (1 a *)*/
public class Casa{
    
    private Habitacion[] habitaciones;
    private int cantidadActual;

    public Casa(){
        
        this.habitaciones = new Habitacion[10];
        this.cantidadActual = 0;
    
    }

    public void construirHabitacion(String nombrePieza){        //      recibe solo el dato primitivo/String, no el objeto ya instanciado
        
        if(cantidadActual < 10){
            
            habitaciones[cantidadActual] = new Habitacion(nombrePieza);
            cantidadActual++;
            
            System.out.println("Se construyó: " + nombrePieza);
        } 
        else{
            
            System.out.println("No hay más espacio en el terreno");
            
        }
        
    }
    
}

/*EJEMPLO DE ASOCIACION*/
public class Paciente{
  
    private String nombre;

    public Paciente(String nombre){
  
        this.nombre = nombre;
  
    }

    public String getNombre(){
        
        return this.nombre;
    
    }
    
}


public class Medico{
    
    private String apellido;
    private Paciente pacienteAsignado;      //      atributo: vínculo estructural , pero sin relación todo-parte

    public Medico(String apellido){
        
        this.apellido = apellido;
    
    }

    public void asignarPaciente(Paciente paciente){
        
        this.pacienteAsignado = paciente;
    
    }
    
}