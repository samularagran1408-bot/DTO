package com.ejemplo.usuarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UsuariosApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(UsuariosApplication.class, args);
        System.out.println("API de Usuarios con DTO iniciada");
    }
}