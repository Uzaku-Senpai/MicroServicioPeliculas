package com.peliculas.microserviciopeliculas.Service;

import com.peliculas.microserviciopeliculas.Repository.peliculasRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class peliculasService {
    private final peliculasRepository repository;

    public peliculasService(peliculasRepository repository){
        this.repository = repository;
    }
    public List<String> listar(){
        return repository.obtenerPeliculas();
    }
    public String agregar(String nombre){
        return repository.agregarPelicula(nombre);
}
    public void eliminar(String nombre){
        repository.eliminarPelicula(nombre);
    }
    public void modificar(String antiguo,String nuevo){
        repository.modificarPelicula(antiguo, nuevo);
    }
    public String buscar(String nombre){
        return repository.buscarPelicula(nombre);
    }

}
