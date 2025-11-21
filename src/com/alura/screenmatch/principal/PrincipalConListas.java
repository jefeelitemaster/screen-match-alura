package com.alura.screenmatch.principal;

import com.alura.screenmatch.modelos.Pelicula;
import com.alura.screenmatch.modelos.Serie;
import com.alura.screenmatch.modelos.Titulo;

import java.lang.reflect.Array;
import java.util.*;

public class PrincipalConListas {
    public static void main(String[] args) {


        Pelicula miPelicula = new Pelicula("Encanto",2021);
        Pelicula otraPelicula = new Pelicula("Avatar",2023);
        var peliculaDeBruno = new Pelicula("El señor de los anillos",2001);

        miPelicula.evalua(9);
        otraPelicula.evalua(6);
        peliculaDeBruno.evalua(10);
        Serie lost = new Serie("Lost",2000 );

        //ArrayList<Titulo> lista = new ArrayList<>();
        List<Titulo> lista = new LinkedList<>();
        lista.add(miPelicula);
        lista.add(otraPelicula);
        lista.add(peliculaDeBruno);

        lista.add(lost);

        for (Titulo item: lista){
            System.out.println(item.getNombre());
            if (item instanceof Pelicula pelicula && pelicula.getClasificacion() > 3){
                //Pelicula pelicula = (Pelicula)item;
                System.out.println(pelicula.getClasificacion());
            }

        }

        Pelicula favorita = new Pelicula("El señor de los anillos", 2001);
        favorita.evalua(10);

        Pelicula otra = new Pelicula("John Wick", 2014);
        otra.evalua(9);

        Serie serie = new Serie("La Casa de Papel", 2017);

        ArrayList<Titulo> nuevaLista = new ArrayList<>();
        nuevaLista.add(favorita);
        nuevaLista.add(otra);
        nuevaLista.add(serie);

        for(Titulo item : nuevaLista) {
            System.out.println("Nombre: " +item.getNombre());
            if (item instanceof Pelicula pelicula && pelicula.getClasificacion() > 2) {
                System.out.println("Clasificacion: " +pelicula.getClasificacion());
            }}

        ArrayList<String> listaDeArtistas = new ArrayList<>();
        listaDeArtistas.add("Pénelope Cruz");
        listaDeArtistas.add("Antonio Banderas");
        listaDeArtistas.add("Ricardo Darin");
        System.out.println("Lista de artistas no ordenada: " + listaDeArtistas);
        Collections.sort(listaDeArtistas);

        System.out.println("Lista de artistas ordenada: " + listaDeArtistas);

        Collections.sort(lista);
        System.out.println("Lista de titulos ordenados: " + lista);

        lista.sort(Comparator.comparing(Titulo::getFechaDeLanzamiento));



    }
}
