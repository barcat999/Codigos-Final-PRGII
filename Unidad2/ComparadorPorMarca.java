import java.util.Comparator;

public class ComparadorPorMarca implements Comparator<Auto>{        //      clase externa dedicada exclusivamente a comparar Autos por marca

    @Override
    public int compare(Auto a1 , Auto a2){

        return a1.getMarca().compareTo(a2.getMarca());

    }

}

/*Para ordenar la lista en el main , le pasás la lista y el juez:*/
Collections.sort(listaDeAutos , new ComparadorPorMarca());
//      o también se puede escribir así:
listaDeAutos.sort(new ComparadorPorMarca());