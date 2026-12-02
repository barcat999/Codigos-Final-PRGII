public class Alumno{
    
    private int matricula;
    
    public Alumno(int matricula){
        
        this.matricula = matricula;
        
    }
    
    @Override
    public boolean equals(Object obj){
        
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        Alumno otro = (Alumno) obj;
        return this.matricula == otro.matricula;
        
    }
    
}

//      en el main:
Alumno a1 = new Alumno(100);
Alumno a2 = new Alumno(100);
Alumno a3 = a1;

System.out.println(a1 == a2);       //      false -> distinta dirección de memoria (identidad)
System.out.println(a1 == a3);       //       true  -> apuntan al mismo objeto
System.out.println(a1.equals(a2));      //      true  -> mismo estado (matricula 100)