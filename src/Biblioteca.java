/**
 * Representa una biblioteca que administra libros y usuarios.
 * Permite registrar libros, realizar préstamos, devoluciones
 * y listar la información registrada.
 */
public class Biblioteca {
    /**
     * Nombre de la biblioteca.
     */
    private String nombre;

    /**
     * Arreglo que almacena los libros registrados en la biblioteca.
     */
    private final Libro[] librosBiblioteca;

    /**
     * Arreglo que almacena los usuarios registrados en la biblioteca.
     */
    private final Usuario[] usuarios;

    /**
     * Cantidad máxima de libros que la biblioteca puede almacenar.
     */
    private static final int LIMITE_LIBROS = 150;

    /**
     * Cantidad máxima de usuarios que se pueden registrar.
     */
    private static final int LIMITE_USUARIOS = 50;

    /**
     * Contador de libros registrados.
     */
    private int contadorLibros;

    /**
     * Contador de usuarios registrados.
     */
    private int contadorUsuarios;

    /**
     * Crea una nueva biblioteca con el nombre indicado.
     *
     * @param nombre nombre de la biblioteca
     * @throws IllegalArgumentException si el nombre es nulo o vacío
     */
    public Biblioteca(String nombre){
        if (nombre==null||nombre.isBlank())throw new IllegalArgumentException("El nombre de la biblioteca no puede ser nulo o vacio");
        this.nombre = nombre;
        this.librosBiblioteca= new Libro[LIMITE_LIBROS];
        this.usuarios = new Usuario[LIMITE_USUARIOS];
    }

    /**
     * Agrega un libro al inventario de la biblioteca.
     *
     * @param libros libro a registrar
     * @throws IllegalArgumentException si el libro es nulo
     * @throws IllegalStateException    si ya no hay espacio para más libros
     */
    public void agregarLibro(Libro libros){
        if (libros==null)throw new IllegalArgumentException("El objeto no puede ser nulo");
        if (contadorLibros==LIMITE_LIBROS)throw new IllegalStateException("No hay espacio para mas libros");
        for (int i=0;i<librosBiblioteca.length;i++){
            if (librosBiblioteca[i]==null){
                librosBiblioteca[i]=libros;
                contadorLibros++;
                return;
            }
        }
    }

    /**
     * Registra un nuevo usuario en la biblioteca.
     *
     * @param u usuario a registrar
     * @throws IllegalArgumentException si el usuario es nulo
     * @throws IllegalStateException    si ya no hay espacio para más usuarios
     */
    public void agregarUsuario(Usuario u){
        if (u==null)throw new IllegalArgumentException("El objeto no puede ser nulo");
        if (contadorUsuarios==LIMITE_USUARIOS)throw new IllegalStateException("No hay espacio para mas usuarios");
        for (int i=0;i<usuarios.length;i++){
            if (usuarios[i]==null){
                usuarios[i]=u;
                contadorUsuarios++;
                break;
            }
        }
    }

    /**
     * Busca un libro por su título.
     *
     * @param titulo título del libro a buscar
     * @return el libro encontrado
     * @throws IllegalArgumentException si el título es nulo o vacío
     * @throws ElementoNoEncontrado     si no existe un libro con ese título
     */
    public Libro buscarLibro(String titulo) throws ElementoNoEncontrado {
        if (titulo==null||titulo.isBlank())throw new IllegalArgumentException("El titulo no puede ser nulo o vacio");
        for (Libro l :librosBiblioteca){
            if (l==null)continue;
            if (l.getTitulo().equalsIgnoreCase(titulo))return l;
        }
        throw new ElementoNoEncontrado("Libro: (" + titulo + ") no existe");
    }

    /**
     * Busca un usuario por su identificador.
     *
     * @param id identificador del usuario
     * @return el usuario encontrado
     * @throws IllegalArgumentException si el id es nulo o vacío
     * @throws ElementoNoEncontrado     si no existe un usuario con ese id
     */
    public Usuario buscarUsuarioId(String id) throws ElementoNoEncontrado {
        if (id==null||id.isBlank())throw new IllegalArgumentException("El id no puede ser nulo o vacio");
        for (Usuario u :usuarios){
            if (u==null)continue;
            if (u.getId().equalsIgnoreCase(id))return u;
        }
        throw new ElementoNoEncontrado("Usuario ID: (" + id + ") no existe");
    }

    /**
     * Realiza el préstamo de un libro a un usuario.
     *
     * @param titulo título del libro a prestar
     * @param id     identificador del usuario
     * @throws IllegalArgumentException si el título o el id son nulos o vacíos
     * @throws ElementoNoEncontrado     si el libro o el usuario no existen
     * @throws IllegalStateException    si el libro no está disponible o el usuario no puede prestar más
     */
    public void prestarLibro(String titulo,String id) throws ElementoNoEncontrado {
        if (titulo==null||titulo.isBlank())throw new IllegalArgumentException("El titulo no puede ser nulo o vacio");
        if (id==null||id.isBlank())throw new IllegalArgumentException("El Id no puede ser nulo o vacio");

        Libro l = buscarLibro(titulo);
        Usuario u = buscarUsuarioId(id);

        if(!l.isDisponible())throw new IllegalStateException("Libro no disponible");
        if (!u.puedePrestar())throw new IllegalStateException("El usuario completo el numero maximo de prestamos");
        u.prestarLibro(l);
        l.setDisponible(false);
        System.out.println("Prestamo exitoso");
    }

    /**
     * Procesa la devolución de un libro por parte de un usuario.
     *
     * @param titulo título del libro a devolver
     * @param id     identificador del usuario
     * @throws IllegalArgumentException si el título o el id son nulos o vacíos
     * @throws ElementoNoEncontrado     si el libro o el usuario no existen
     * @throws IllegalStateException    si el libro no pertenece al usuario o ya estaba disponible
     */
    public void devolverLibro(String titulo,String id) throws ElementoNoEncontrado {
        if (titulo==null||titulo.isBlank())throw new IllegalArgumentException("El titulo no puede ser nulo o vacio");
        if (id==null||id.isBlank())throw new IllegalArgumentException("El Id no puede ser nulo o vacio");

        Libro l = buscarLibro(titulo);
        Usuario u = buscarUsuarioId(id);

        if (!u.tengoLibro(l))throw new IllegalStateException("El libro no pertenece a este usuario");
        if (l.isDisponible())throw new IllegalStateException("ERROR");

        u.devolverLibro(l);
        l.setDisponible(true);
        System.out.println("Devolucion exitosa");
    }

    /**
     * Muestra por consola todos los libros registrados en la biblioteca.
     *
     * @throws IllegalStateException si no hay libros registrados
     */
    public void listarLibros(){
        if (contadorLibros==0)throw new IllegalStateException("No hay ningun libro registrado");
        for (Libro l: librosBiblioteca){
            if (l==null)continue;
            System.out.println("Titulo: "+l.getTitulo()+" Autor: "+l.getAutor()+" Estado: "+(l.isDisponible() ? "Disponible" : "Prestado"));
        }
    }

    /**
     * Muestra por consola todos los usuarios registrados en la biblioteca.
     *
     * @throws IllegalStateException si no hay usuarios registrados
     */
    public void listarUsuarios(){
        if (contadorUsuarios==0)throw new IllegalStateException("No hay ningun usuario registrado");
        for (Usuario u: usuarios){
            if (u==null){
                continue;
            }
            System.out.println("Nombre: "+u.getNombre()+" ID: "+u.getId());
        }
    }

    /**
     * Obtiene el nombre de la biblioteca.
     *
     * @return nombre de la biblioteca
     */
    public String getNombre(){
        return nombre;
    }
}
