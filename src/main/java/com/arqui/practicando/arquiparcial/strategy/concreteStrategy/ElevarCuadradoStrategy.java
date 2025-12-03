package com.arqui.practicando.arquiparcial.strategy.concreteStrategy;

import java.util.Arrays;

import com.arqui.practicando.arquiparcial.strategy.interface.VectorStrategy;

public class ElevarCuadradoStrategy implements VectorStrategy  {
 @Override
    public int[] execute(int[] data) {
        int[] resultado = new int[data.length];
        
        for (int i = 0; i < data.length; i++) {
            resultado[i] = data[i] * data[i];
        }
        
        System.out.println("  Entrada: " + Arrays.toString(data));
        System.out.println("  Resultado: " + Arrays.toString(resultado));
        
        return resultado;
    }
    
    @Override
    public String getNombre() {
        return "Elevar al Cuadrado";
    }
}
