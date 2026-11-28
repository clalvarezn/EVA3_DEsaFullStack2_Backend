package com.levelup.backend.config;

import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value; import org.springframework.boot.ApplicationRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
import com.levelup.backend.service.AuthService;

@Configuration public class AdminBootstrap {
 private static final Logger log=LoggerFactory.getLogger(AdminBootstrap.class);
 @Bean ApplicationRunner crearAdminInicial(AuthService auth,@Value("${app.admin.email:}") String email,@Value("${app.admin.password:}") String password){
  return args->{if(email.isBlank()||password.isBlank()){log.warn("ADMIN inicial no creado: configura ADMIN_EMAIL y ADMIN_PASSWORD como variables de entorno.");return;}
   try{auth.crearUsuario(email,password,"ADMIN");log.info("Usuario administrador inicial creado.");}
   catch(org.springframework.web.server.ResponseStatusException e){if(e.getStatusCode().value()==409)log.info("El administrador inicial ya existe.");else throw e;}
  };
 }
}
