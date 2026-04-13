package Clase;

public class Prestamo {

    private int id;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private Usuario usuario;
    private Libro libro;

    public Prestamo(int id, String fechaPrestamo, String fechaDevolucion, Usuario usuario, Libro libro) {
        this.id = id;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.usuario = usuario;
        this.libro = libro;
    }

    public int getId() {
        return id;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public void realizarPrestamo() {
        if (libro.isDisponible()) {
            libro.setDisponible(false);
            usuario.agregarPrestamo(this);

            System.out.println("Préstamo realizado correctamente.");
            System.out.println("Usuario: " + usuario.getNombre());
            System.out.println("Libro: " + libro.getTitulo());
            System.out.println("Fecha de préstamo: " + fechaPrestamo);
            System.out.println("Fecha de devolución: " + fechaDevolucion);
        } else {
            System.out.println("El libro no está disponible.");
        }
    }

    public void devolverLibro() {
        libro.setDisponible(true);
        System.out.println("Libro devuelto correctamente: " + libro.getTitulo());
    }
}