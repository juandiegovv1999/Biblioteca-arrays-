/**
 * Representa un usuario de la biblioteca.
 * Cada usuario puede tomar prestados hasta un número limitado de libros.
 */
public class Usuario {

    /*
     * Identificador unico del usuario.
     */
    private final String id;

    /*
     * Nombre del usuario.
     */
    private final String nombre;

    /*
     * Arreglo que almacena los libros al usuario.
     */
    private final Libro[] libros;

    /*
     * Numero maximo de libros que un usuario puede tener prestados al mismo tiempo.
     */
    private static final int MAXIMO_LIBROS_USUARIO = 3;

    /*
     * Cantidad actual de libros prestados al usuario.
     */
    private int cantidadLibros;

    /**
     * Crea un nuevo usuario con un id y un nombre.
     *
     * @param id     identificador del usuario
     * @param nombre nombre del usuario
     * @throws IllegalArgumentException si el id o el nombre son nulos o vacíos
     */
    public Usuario(String id,String nombre){
        if (id==null || id.isBlank())throw new IllegalArgumentException("El id no puede ser nulo o vacio");
        if (nombre==null||nombre.isBlank())throw new IllegalArgumentException("El nombre no puede ser nulo o vacio");
        this.id=id;
        this.nombre=nombre;
        this.libros = new Libro[MAXIMO_LIBROS_USUARIO];
    }

    /**
     * Indica si el usuario puede tomar prestado al menos un libro más.
     *
     * @return {@code true} si no ha alcanzado el límite de libros prestados,
     *         {@code false} en caso contrario
     */
    public boolean puedePrestar(){
        return cantidadLibros < MAXIMO_LIBROS_USUARIO;
    }

    /**
     * Registra el préstamo de un libro para este usuario.
     *
     * @param l libro a prestar
     * @throws IllegalArgumentException si el libro es nulo
     */
    public void prestarLibro(Libro l){
        if (l==null)throw new IllegalStateException("El libro no puede ser nulo");
        for (int i=0;i< libros.length;i++){
            if (libros[i]==null){
                libros[i]=l;
                cantidadLibros++;
                return;
            }
        }
    }

    /**
     * Verifica si el usuario posee actualmente el libro indicado.
     * La comparación se hace por referencia (mismo objeto en memoria).
     *
     * @param l libro a verificar
     * @return {@code true} si el usuario tiene ese libro, {@code false} en caso contrario
     */
    public boolean tengoLibro(Libro l){
        if (l==null)return false;
        for (int i=0;i< libros.length;i++){
            if (libros[i]==l)return true;
        }
        return false;
    }

    /**
     * Registra la devolución de un libro prestado por el usuario.
     *
     * @param l libro a devolver
     * @throws IllegalArgumentException si el libro es nulo
     */
    public void devolverLibro(Libro l){
        if (l==null)throw new IllegalArgumentException("El libro no puede ser nulo");
        for (int i=0;i< libros.length;i++){
            if (libros[i]==l)libros[i]=null;
            cantidadLibros--;
            return;
        }
    }

    /**
     * Obtiene el identificador del usuario.
     *
     * @return id del usuario
     */
    public String getId() {
        return id;
    }

    /**
     * Obtiene el nombre del usuario.
     *
     * @return nombre del usuario
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el arreglo de libros actualmente prestados al usuario.
     *
     * @return arreglo de libros
     */
    public Libro[] getLibros() {
        return libros;
    }
}
