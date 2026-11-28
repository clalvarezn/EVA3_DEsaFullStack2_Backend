package com.levelup.backend.service;
import java.time.Instant;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.levelup.backend.model.Blog;
import com.levelup.backend.repository.blogs.BlogRepository;
@Service
public class BlogService {
 private final BlogRepository repo;
 public BlogService(BlogRepository repo){this.repo=repo;}
 public List<Blog> publicados(){return repo.findByPublicadoTrueOrderByPublicadoEnDesc();}
 public List<Blog> todos(){return repo.findAll();}
 public Blog obtenerPublico(String id){Blog b=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Artículo no encontrado.")); if(!b.isPublicado()) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Artículo no encontrado."); return b;}
 public Blog crear(Blog b){validar(b); Instant now=Instant.now(); b.setCreadoEn(now); b.setActualizadoEn(now); b.setPublicadoEn(b.isPublicado()?now:null); return repo.save(b);}
 public Blog actualizar(String id,Blog datos){Blog b=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Artículo no encontrado.")); validar(datos); boolean estaba=b.isPublicado(); b.setTitulo(datos.getTitulo().trim()); b.setResumen(datos.getResumen().trim()); b.setImagen(datos.getImagen().trim()); b.setContenido(datos.getContenido().trim()); b.setPublicado(datos.isPublicado()); b.setActualizadoEn(Instant.now()); if(!estaba && b.isPublicado()) b.setPublicadoEn(Instant.now()); if(!b.isPublicado()) b.setPublicadoEn(null); return repo.save(b);}
 public void eliminar(String id){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Artículo no encontrado."); repo.deleteById(id);}
 private void validar(Blog b){if(b.getTitulo()==null||b.getTitulo().isBlank()||b.getTitulo().length()>160) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El título es obligatorio (máximo 160 caracteres)."); if(b.getResumen()==null||b.getResumen().isBlank()||b.getResumen().length()>600) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El resumen es obligatorio (máximo 600 caracteres)."); if(b.getImagen()==null||!b.getImagen().matches("https?://.+")) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"La imagen debe ser una URL HTTP o HTTPS."); if(b.getContenido()==null||b.getContenido().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El contenido es obligatorio.");}
}
