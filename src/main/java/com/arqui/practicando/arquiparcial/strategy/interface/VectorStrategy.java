
public interface VectorStrategy {
    /**
     * Ejecuta la operación sobre el vector
     * 
     * @param data Vector de entrada
     * @return Vector transformado
     */
    int[] execute(int[] data);

    /**
     * Obtiene el nombre descriptivo de la estrategia
     * 
     * @return Nombre de la estrategia
     */
    String getNombre();
}