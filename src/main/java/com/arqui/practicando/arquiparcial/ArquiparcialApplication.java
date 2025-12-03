package com.arqui.practicando.arquiparcial;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.thymeleaf.standard.inline.OutputExpressionInlinePreProcessorHandler;

@SpringBootApplication
public class ArquiparcialApplication {

	public static void main(String[] args) {
		SpringApplication.run(ArquiparcialApplication.class, args);
		int[] numeros = { 1, 2, 3, 4, 5 };
		cuadrado(numeros);
	}

	public static void cuadrado(int[] x) {
		System.out.println("Hola desde Spring Boot" + Arrays.toString(x));
	}

}
