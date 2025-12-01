/**
 * Excepción personalizada que se utiliza cuando no se encuentra
 * un elemento esperado dentro del sistema (libro o usuario).
 */
public class ElementoNoEncontrado extends Exception {

    /**
     * Crea una nueva excepción con el mensaje indicado.
     *
     * @param mensaje descripción del error
     */
    public ElementoNoEncontrado(String mensaje) {
        super(mensaje);
    }
}
