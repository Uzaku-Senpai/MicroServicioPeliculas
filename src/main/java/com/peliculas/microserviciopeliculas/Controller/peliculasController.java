package com.peliculas.microserviciopeliculas.Controller;

import com.peliculas.microserviciopeliculas.Service.peliculasService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/peliculas")
public class peliculasController {
    private final peliculasService service;

    public peliculasController(peliculasService service){
        this.service = service;
    }
    @GetMapping("/listar")
    public List<String> listar(){
        return service.listar();
    }
    @PostMapping("/agregar")
        public String agregar(@RequestBody Map<String,String> body){
        String nombre = body.get("nombre");
        return service.agregar(nombre);
}
    @DeleteMapping("/eliminar/{nombre}")
    public String eliminar(@PathVariable String nombre){
        service.eliminar(nombre);
        return "Pelicula " + nombre + " eliminada";
    }
    @PutMapping("/modificar")
    public String modificar(@RequestBody Map<String,String>body){
        String antiguo = body.get("antiguo");
        String nuevo = body.get("nuevo");
        service.modificar(antiguo, nuevo);
        return "Pelicula " + antiguo + " modificada a " + nuevo;
    }
    @GetMapping("/buscar/{nombre}")
    public String buscar(@PathVariable String nombre){
        return service.buscar(nombre);
        
    }
}