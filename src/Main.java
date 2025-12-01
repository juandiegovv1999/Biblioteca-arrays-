import java.util.Scanner;

/**
 * Clase principal del sistema de biblioteca.
 * Permite interactuar con la biblioteca mediante un menú en consola.
 */
public class Main {

    /**
     * Punto de entrada del programa.
     * Muestra un menú para gestionar usuarios, libros, préstamos y devoluciones.
     *
     * @param args argumentos de la línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca("Lectura viva");
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- " + biblioteca.getNombre() + " ---");
            System.out.println("1. Crear usuario");
            System.out.println("2. Crear libro");
            System.out.println("3. Listar libros");
            System.out.println("4. Listar Usuarios");
            System.out.println("5. Prestar libro");
            System.out.println("6. Devolver libro");
            System.out.println("7. Salir");

            int opcion = sc.nextInt(); // Limpiar buffer
            sc.nextLine();

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Id: ");
                        String id = sc.nextLine();

                        biblioteca.agregarUsuario(new Usuario(id,nombre));
                        break;

                    case 2:
                        System.out.print("Titulo: ");
                        String titulo = sc.nextLine();

                        System.out.print("Autor: ");
                        String autor = sc.nextLine();

                        if (autor.isBlank())biblioteca.agregarLibro(new Libro(titulo));
                        else biblioteca.agregarLibro(new Libro(titulo,autor));
                        break;

                    case 3:
                        biblioteca.listarLibros();
                        break;

                    case 4:
                        biblioteca.listarUsuarios();
                        break;

                    case 5:
                        System.out.print("Titulo libro: ");
                        titulo = sc.nextLine();

                        System.out.print("id usuario: ");
                        id = sc.nextLine();

                        biblioteca.prestarLibro(titulo,id);
                        break;
                    case 6:
                        System.out.print("Titulo libro: ");
                        titulo = sc.nextLine();

                        System.out.print("id usuario: ");
                        id = sc.nextLine();

                        biblioteca.devolverLibro(titulo,id);
                        break;
                    case 7:
                        System.out.println("Saliendo...");
                        return;

                    default:
                        System.out.println("Opción inválida");
                }

            } catch (ElementoNoEncontrado e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Datos inválidos: " + e.getMessage());
            } catch (IllegalStateException e) {
                System.out.println("Estados inválidos: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
    }
    }

    /**
     * Método auxiliar para realizar pruebas unitarias simples
     * sobre la funcionalidad de la biblioteca sin usar la consola.
     *
     * @throws ElementoNoEncontrado si algún elemento buscado no existe
     */
    public static void pruebas() throws ElementoNoEncontrado {
        // PRUEBAS UNITARIAS
        //Creacion de biblioteca
        Biblioteca biblioteca = new Biblioteca("Lectura viva");
        //Creacion de usuarios
        Usuario u1 = new Usuario("123","juan");
        Usuario u2 = new Usuario("124","diego");
        Usuario u3 = new Usuario("125","vera");
        /*Prueba metodo listarUsuarios sin haberlos agregado,Lanza excepcion(No hay ningun libro registrado)
        biblioteca.listarUsuarios();
        */
        //Agregar usuarios a biblioteca
        biblioteca.agregarUsuario(u1);
        biblioteca.agregarUsuario(u2);
        biblioteca.agregarUsuario(u3);
        //Prueba metodo listarUsuarios con objetos ya agregados
        biblioteca.listarUsuarios();
        //Creacion de libros
        Libro l1 = new Libro("principito");
        Libro l2 = new Libro("hola");
        Libro l3 = new Libro("habitos","joel");
        Libro l4 = new Libro("atomicos","oscar");
        /*Prueba metodo listarLibros sin haberlos agregado,Lanza excepcion(No hay ningun libro registrado)
        biblioteca.listarLibros();
        */
        //Agregar libros a biblioteca
        biblioteca.agregarLibro(l1);
        biblioteca.agregarLibro(l2);
        biblioteca.agregarLibro(l3);
        biblioteca.agregarLibro(l4);
        //Prueba metodo listarLibros con objetos ya agregados
        biblioteca.listarLibros();
        /*Prueba metodo buscar usuario invalido
        biblioteca.buscarUsuarioId("a");
        */
        //Prueba buscar usuario valido
        System.out.println(biblioteca.buscarUsuarioId("123"));
        /*Prueba metodo buscar libro invalido
        biblioteca.buscarLibro("juan");
        */
        //Prueba buscar libro valido
        System.out.println(biblioteca.buscarLibro("hola"));
        //Prueba prestar libro
        biblioteca.prestarLibro("hola","123");
        /*Prueba prestar libro ya prestado
        biblioteca.prestarLibro("hola","124");
        */
        //Prueba prestar mas de 3 libros(limite 3)
        biblioteca.prestarLibro("principito","123");
        biblioteca.prestarLibro("habitos","123");
        //biblioteca.prestarLibro("atomicos","123");
        //listar estado libros
        biblioteca.listarLibros();
        //Prueba devolver libro con listar antes y despues
        biblioteca.devolverLibro("principito","123");
        biblioteca.listarLibros();
        //Prueba devolver libro no prestado
        biblioteca.devolverLibro("atomicos","123");
        }
    }
