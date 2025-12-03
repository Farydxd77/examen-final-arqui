package com.arqui.practicando.arquiparcial.strategy;

/**
 * Contexto - Mantiene una referencia a la estrategia actual
 * y delega la ejecución a la estrategia seleccionada
 */
public class Contexto {

    // Referencia a la estrategia actual
    private VectorStrategy strategy;

    /**
     * Constructor que permite establecer la estrategia inicial
     * 
     * @param strategy Estrategia a utilizar
     */
    public Contexto(VectorStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Permite cambiar la estrategia en tiempo de ejecución
     * 
     * @param strategy Nueva estrategia
     */
    public void setStrategy(VectorStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Ejecuta la operación usando la estrategia actual
     * 
     * @param data Vector de datos
     * @return Vector transformado
     */
    public int[] ejecutarOperacion(int[] data) {
        System.out.println("\n>>> Ejecutando estrategia: " + strategy.getNombre());
        return strategy.execute(data);
    }
}