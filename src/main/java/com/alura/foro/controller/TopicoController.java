package com.alura.foro.controller;

import com.alura.foro.domain.Topico;
import com.alura.foro.dto.DatosActualizarTopico;
import com.alura.foro.dto.DatosRegistroTopico;
import com.alura.foro.dto.DatosRespuestaTopico;
import com.alura.foro.repository.TopicoRepository;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;


    // LISTAR TOPICOS CON PAGINACION
    @GetMapping
    public ResponseEntity listarTopicos(Pageable pageable) {

        var page = repository.findAll(pageable)
                .map(DatosRespuestaTopico::new);

        return ResponseEntity.ok(page);
    }


    // CREAR TOPICO
    @PostMapping
    public ResponseEntity registrarTopico(@RequestBody @Valid DatosRegistroTopico datos) {

        // VALIDAR DUPLICADOS
        if(repository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())){
            return ResponseEntity.badRequest().body("Topico duplicado");
        }

        Topico topico = new Topico();

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(datos.autor());
        topico.setCurso(datos.curso());
        topico.setFechaCreacion(LocalDateTime.now());

        repository.save(topico);

        return ResponseEntity.ok(new DatosRespuestaTopico(topico));
    }


    // ACTUALIZAR TOPICO
    @PutMapping
    public ResponseEntity actualizarTopico(@RequestBody @Valid DatosActualizarTopico datos) {

        Topico topico = repository.getReferenceById(datos.id());

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());

        return ResponseEntity.ok(new DatosRespuestaTopico(topico));
    }


    // ELIMINAR TOPICO
    @DeleteMapping("/{id}")
    public ResponseEntity eliminarTopico(@PathVariable Long id) {

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }

}