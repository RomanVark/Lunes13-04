package Clase;

public class Main {

    public static void main(String[] args) {

        Libro libro1 = new Libro(1, "POO en Java", "Autor X");
        Libro libro2 = new Libro(2, "Estructura de Datos", "Autor Y");

        Usuario usuario1 = new Usuario(1, "Ana", "ana@mail.com");

        System.out.println("=== INFORMACIÓN DEL LIBRO 1 ===");
        libro1.mostrarInfo();

        System.out.println("\n=== REALIZAR PRÉSTAMO ===");
        Prestamo prestamo1 = new Prestamo(1, "13/04/2026", "20/04/2026", usuario1, libro1);
        prestamo1.realizarPrestamo();

        System.out.println("\n=== ESTADO DEL LIBRO DESPUÉS DEL PRÉSTAMO ===");
        libro1.mostrarInfo();

        System.out.println("\n=== PRÉSTAMOS DEL USUARIO ===");
        usuario1.mostrarPrestamos();

        System.out.println("\n=== INTENTAR PRESTAR EL MISMO LIBRO OTRA VEZ ===");
        Prestamo prestamo2 = new Prestamo(2, "14/04/2026", "21/04/2026", usuario1, libro1);
        prestamo2.realizarPrestamo();

        System.out.println("\n=== DEVOLVER LIBRO ===");
        prestamo1.devolverLibro();

        System.out.println("\n=== ESTADO FINAL DEL LIBRO ===");
        libro1.mostrarInfo();

        System.out.println("\n=== PRESTAR OTRO LIBRO ===");
        Prestamo prestamo3 = new Prestamo(3, "15/04/2026", "22/04/2026", usuario1, libro2);
        prestamo3.realizarPrestamo();

        System.out.println("\n=== PRÉSTAMOS ACTUALES DEL USUARIO ===");
        usuario1.mostrarPrestamos();
    }
}