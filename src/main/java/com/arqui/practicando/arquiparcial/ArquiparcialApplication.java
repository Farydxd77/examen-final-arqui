package com.arqui.practicando.arquiparcial;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.arqui.practicando.arquiparcial.strategy.Contexto;
import com.arqui.practicando.arquiparcial.strategy.ElevarCuadradoStrategy;
import com.arqui.practicando.arquiparcial.strategy.SumarUnoStrategy;
import com.arqui.practicando.arquiparcial.strategy.VectorStrategy;

@SpringBootApplication
public class ArquiparcialApplication {

	public static void main(String[] args) {
		SpringApplication.run(ArquiparcialApplication.class, args);

		// Vector de entrada
		int[] numeros = { 1, 2, 3, 4, 5 };
		System.out.println("=".repeat(60));
		System.out.println("PATRÓN STRATEGY - Operaciones sobre Vectores");
		System.out.println("=".repeat(60));
		System.out.println("Vector original: " + Arrays.toString(numeros));

		// Cliente usando el patrón Strategy

		// 1. Crear estrategia de elevar al cuadrado
		VectorStrategy estrategiaCuadrado = new ElevarCuadradoStrategy();
		Contexto contexto = new Contexto(estrategiaCuadrado);
		int[] resultadoCuadrado = contexto.ejecutarOperacion(numeros);

		// 2. Cambiar a estrategia de sumar +1
		VectorStrategy estrategiaSumar = new SumarUnoStrategy();
		contexto.setStrategy(estrategiaSumar);
		int[] resultadoSuma = contexto.ejecutarOperacion(numeros);

		// 3. Podemos volver a cambiar de estrategia dinámicamente
		System.out.println("\n" + "=".repeat(60));
		System.out.println("Aplicando ambas estrategias en secuencia:");
		System.out.println("=".repeat(60));

		contexto.setStrategy(estrategiaCuadrado);
		int[] paso1 = contexto.ejecutarOperacion(numeros);

		contexto.setStrategy(estrategiaSumar);
		int[] resultadoFinal = contexto.ejecutarOperacion(paso1);

		System.out.println("\n" + "=".repeat(60));
		System.out.println("RESUMEN FINAL:");
		System.out.println("=".repeat(60));
		System.out.println("Vector original: " + Arrays.toString(numeros));
		System.out.println("Después de elevar al cuadrado: " + Arrays.toString(resultadoCuadrado));
		System.out.println("Después de sumar +1: " + Arrays.toString(resultadoSuma));
		System.out.println("Cuadrado + Suma +1: " + Arrays.toString(resultadoFinal));
		System.out.println("=".repeat(60));
	}

}