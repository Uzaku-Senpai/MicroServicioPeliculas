package com.peliculas.microserviciopeliculas.Repository;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class peliculasRepository {

    private List<String> Peliculas = new ArrayList<>();
    
    public peliculasRepository(){
    Peliculas.add("Pokemon");
    Peliculas.add("El dorado");
    Peliculas.add("Mortal combat");
    }

    public List<String> obtenerPeliculas () {
    return Peliculas;
    }
    //(post)
    public String agregarPelicula(String nombre){
    for (String pelicula : Peliculas) {
        if (pelicula.equalsIgnoreCase(nombre)) {
            return "La película ya existe";
        }
    }
    Peliculas.add(nombre);
    return "Película agregada correctamente";
}
    //(delete)
    public void eliminarPelicula(String nombre){
        Peliculas.remove(nombre);
    }
    //(Put)
    public void modificarPelicula(String antiguo,String nuevo){
        int index = Peliculas.indexOf(antiguo);
        if (index != -1) {
            Peliculas.set(index, nuevo);
        }
    }
    //(get)
    public String buscarPelicula(String nombre){
        if (Peliculas.contains(nombre)){
            return "Pelicula " + nombre + " encontrada";
        }
        return "No encontrada";
    }
}