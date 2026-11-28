package com.levelup.backend.model;

import java.time.Instant;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
public class Usuario {
    @Id private String id;
    @Indexed(unique = true) private String correo;
    private String passwordHash;
    private String rol;
    private boolean activo = true;
    private Instant creadoEn = Instant.now();
    private String refreshTokenHash;
    private Instant refreshTokenExpiresAt;

    public String getId(){return id;} public void setId(String id){this.id=id;}
    public String getCorreo(){return correo;} public void setCorreo(String correo){this.correo=correo;}
    public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String p){this.passwordHash=p;}
    public String getRol(){return rol;} public void setRol(String r){this.rol=r;}
    public boolean isActivo(){return activo;} public void setActivo(boolean a){this.activo=a;}
    public Instant getCreadoEn(){return creadoEn;} public void setCreadoEn(Instant i){this.creadoEn=i;}
    public String getRefreshTokenHash(){return refreshTokenHash;} public void setRefreshTokenHash(String h){this.refreshTokenHash=h;}
    public Instant getRefreshTokenExpiresAt(){return refreshTokenExpiresAt;} public void setRefreshTokenExpiresAt(Instant e){this.refreshTokenExpiresAt=e;}
}
