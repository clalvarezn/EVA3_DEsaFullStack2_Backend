package com.levelup.backend.controller;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.levelup.backend.model.Blog;
import com.levelup.backend.service.BlogService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
@RestController @RequestMapping("/api/blogs") @Tag(name="Blogs",description="Consulta pública y administración de artículos")
public class BlogController {
 private final BlogService service; public BlogController(BlogService s){service=s;}
 @GetMapping @Operation(summary="Listar artículos publicados") public List<Blog> publicados(){return service.publicados();}
 @GetMapping("/{id}") @Operation(summary="Obtener artículo publicado") public Blog obtener(@PathVariable String id){return service.obtenerPublico(id);}
 @GetMapping("/admin") @Operation(summary="Listar todos los artículos (solo ADMIN)") public List<Blog> todos(){return service.todos();}
 @PostMapping @Operation(summary="Crear artículo (solo ADMIN)") public ResponseEntity<Blog> crear(@Valid @RequestBody BlogRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r.toBlog()));}
 @PutMapping("/{id}") @Operation(summary="Editar artículo (solo ADMIN)") public Blog actualizar(@PathVariable String id,@Valid @RequestBody BlogRequest r){return service.actualizar(id,r.toBlog());}
 @DeleteMapping("/{id}") @Operation(summary="Eliminar artículo (solo ADMIN)") public ResponseEntity<Void> eliminar(@PathVariable String id){service.eliminar(id);return ResponseEntity.noContent().build();}
 public record BlogRequest(@NotBlank @Size(max=160) String titulo,@NotBlank @Size(max=600) String resumen,@NotBlank String imagen,@NotBlank String contenido,boolean publicado){Blog toBlog(){Blog b=new Blog();b.setTitulo(titulo);b.setResumen(resumen);b.setImagen(imagen);b.setContenido(contenido);b.setPublicado(publicado);return b;}}
}
