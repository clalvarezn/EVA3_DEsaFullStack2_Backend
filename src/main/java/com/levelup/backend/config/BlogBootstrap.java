package com.levelup.backend.config;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.levelup.backend.model.Blog;
import com.levelup.backend.repository.blogs.BlogRepository;
@Configuration public class BlogBootstrap {
 @Bean CommandLineRunner cargarBlogsIniciales(BlogRepository repo){return args->{
  List<Blog> iniciales=List.of(
   crear("Guía para elegir tu primera tarjeta de vídeo","Antes de elegir una tarjeta gráfica, considera la resolución en la que jugarás, el rendimiento esperado, la memoria disponible, el consumo energético y la compatibilidad con tu equipo.","https://images.unsplash.com/photo-1791395183740-c9d238025c7d?q=80&w=1170&auto=format&fit=crop","Elegir una tarjeta gráfica comienza por definir tu presupuesto y la resolución deseada. Para jugar en Full HD, prioriza rendimiento por precio; para 1440p o 4K, considera más potencia y memoria. Revisa consumo, conectores y espacio disponible. Confirma que la fuente y el gabinete sean compatibles con la tarjeta elegida. También compara pruebas independientes, tecnologías de escalado y garantía. Revisa opiniones sobre ruido y temperaturas, y confirma que el modelo elegido tenga conexiones adecuadas para tus monitores y ventilación adecuada."),
   crear("Mantenimiento preventivo: ¿cada cuánto limpiar tu PC?","Mantener el equipo limpio ayuda a controlar las temperaturas. Revisa periódicamente filtros, ventiladores y rejillas; desconecta el equipo antes de limpiarlo y evita líquidos sobre los componentes.","https://images.unsplash.com/photo-1721333088976-33173bdc59a2?q=80&w=1170&auto=format&fit=crop","Mantener tu PC limpia ayuda a conservar temperaturas estables y proteger sus componentes. Como referencia, limpia filtros y rejillas cada uno o dos meses, si tienes mascotas o mucho polvo. Apaga y desconecta el equipo antes de comenzar. Usa aire comprimido en ráfagas cortas, manteniendo ventiladores inmóviles para evitar dañarlos. Retira el polvo de filtros, ventiladores y disipadores con cuidado; nunca apliques líquidos directamente sobre las piezas. Revisa que los cables no bloqueen el flujo de aire. Si las temperaturas siguen altas, considera renovar la pasta térmica o consultar a un técnico. La frecuencia depende del ambiente y del uso.")
  );
  for(Blog b:iniciales) if(repo.findAll().stream().noneMatch(x->x.getTitulo()!=null && x.getTitulo().equalsIgnoreCase(b.getTitulo()))) repo.save(b);
 };}
 private Blog crear(String t,String r,String i,String c){Blog b=new Blog();b.setTitulo(t);b.setResumen(r);b.setImagen(i);b.setContenido(c);b.setPublicado(true);b.setCreadoEn(java.time.Instant.now());b.setActualizadoEn(java.time.Instant.now());b.setPublicadoEn(java.time.Instant.now());return b;}
}
