package com.levelup.backend.model;

import java.time.Instant;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "blogs")
public class Blog {
    @Id private String id;
    private String titulo;
    private String resumen;
    private String imagen;
    private String contenido;
    private boolean publicado;
    private Instant creadoEn = Instant.now();
    private Instant actualizadoEn = Instant.now();
    private Instant publicadoEn;
    public String getId(){return id;} public void setId(String v){id=v;}
    public String getTitulo(){return titulo;} public void setTitulo(String v){titulo=v;}
    public String getResumen(){return resumen;} public void setResumen(String v){resumen=v;}
    public String getImagen(){return imagen;} public void setImagen(String v){imagen=v;}
    public String getContenido(){return contenido;} public void setContenido(String v){contenido=v;}
    public boolean isPublicado(){return publicado;} public void setPublicado(boolean v){publicado=v;}
    public Instant getCreadoEn(){return creadoEn;} public void setCreadoEn(Instant v){creadoEn=v;}
    public Instant getActualizadoEn(){return actualizadoEn;} public void setActualizadoEn(Instant v){actualizadoEn=v;}
    public Instant getPublicadoEn(){return publicadoEn;} public void setPublicadoEn(Instant v){publicadoEn=v;}
}
