package ort.da.sistemafacturas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ort.da.sistemafacturas.modelo.DatosPrueba;

@SpringBootApplication
public class FacturasApplication {

	public static void main(String[] args) {
            DatosPrueba.cargar();
            SpringApplication.run(FacturasApplication.class, args);
	}
}
