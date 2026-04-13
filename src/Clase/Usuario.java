package Clase;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private int id;
    private String nombre;
    private String correo;
    private List<Prestamo> prestamos;

    public Usuario(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.prestamos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    public void agregarPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    public void mostrarPrestamos() {
        System.out.println("Préstamos del usuario " + nombre + ":");

        if (prestamos.isEmpty()) {
            System.out.println("No tiene préstamos registrados.");
        } else {
            for (Prestamo p : prestamos) {
                System.out.println("ID préstamo: " + p.getId() +
                        " | Libro: " + p.getLibro().getTitulo());
            }
        }
    }
}