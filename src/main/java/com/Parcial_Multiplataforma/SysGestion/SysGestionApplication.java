package com.Parcial_Multiplataforma.SysGestion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SysGestionApplication {

	public static void main(String[] args) {
		SpringApplication.run(SysGestionApplication.class, args);
	}

}
