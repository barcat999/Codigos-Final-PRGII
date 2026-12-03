public class Auto implements Comparable<Auto>{
    
    private String marca;
    private int anio;

    public Auto(String marca , int anio){

        this.marca = marca;
        this.anio = anio;
    
    }
    
    @Override
    public int compareTo(Auto otro){        //      orden natural: por año (de mas viejo a mas nuevo)

        return Integer.compare(this.anio, otro.anio);

    }

}

/*Para ordenar la lista en el main , simplemente llamás a:*/
Collections.sort(listaDeAutos);     //      Java usa automáticamente el compareTo de Auto