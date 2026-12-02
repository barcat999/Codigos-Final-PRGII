public abstract class Empleado{     //      CLASE ABSTRACTA: No se puede hacer new Empleado(...)
    
    protected String nombre;
    protected double sueldoBase;

    public Empleado(String nombre, double sueldoBase){      //      constructor en clase abstracta: inicializa los atributos comunes
        
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
    
    }

    
    public String getNombre(){      //      metodo concreto: todas las hijas lo heredan igual
    
        return this.nombre;
        
    }

    public abstract double calcularSueldo();        //      metodo abstracto: obliga a cada hija a definir su propia fórmula
    
}

public class Vendedor extends Empleado{     // SUBCLASE CONCRETA 1
    
    private double comisiones;

    public Vendedor(String nombre, double sueldoBase, double comisiones){
    
        super(nombre, sueldoBase);      //      llama al constructor de Empleado (1ra línea obligatoria)
        this.comisiones = comisiones;
        
    }

    @Override
    public double calcularSueldo(){
        
        return this.sueldoBase + this.comisiones;
    
    }

}

public class Gerente extends Empleado{     //       SUBCLASE CONCRETA 2 

    private double bonoFijo;

    public Gerente(String nombre, double sueldoBase, double bonoFijo) {
        
        super(nombre, sueldoBase);      //      reutiliza la inicialización del padre
        this.bonoFijo = bonoFijo;
        
    }

    @Override
    public double calcularSueldo(){
        
        return this.sueldoBase + this.bonoFijo;
        
    }
    
}