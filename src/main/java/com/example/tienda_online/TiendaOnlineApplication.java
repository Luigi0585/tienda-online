package com.example.tienda_online;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TiendaOnlineApplication {

	public static void main(String[] args) {
		SpringApplication.run(TiendaOnlineApplication.class, args);
	}

}

/*
Montar entidad, repositorio y servicio para cada tabla de la base de datos. ES LO PRIMERO QUE 
SE DEBE HACER ANTES DE SEGUIR.
*/

/*Los campos de "descripcion" de las tablas pueden ser nulos dentro de dichas tablas en la
base de datos.*/