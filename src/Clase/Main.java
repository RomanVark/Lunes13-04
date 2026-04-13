package Clase;

public class Main {

    public static void main(String[] args) {

        Libro libro = new Libro(1, "POO en Java", "Autor X");
        Usuario usuario = new Usuario(1, "Ana", "ana@mail.com");

        libro.mostrarInfo();

        Prestamo prestamo = new Prestamo(
                1,
                "13/04/2026",
                "20/04/2026",
                usuario,
                libro
        );

        prestamo.realizarPrestamo();
        usuario.mostrarPrestamos();
        prestamo.devolverLibro();
        libro.mostrarInfo();
    }
}