/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author James Rios
 */
public class PaqueteTuristico {

    private final int id;
    private String destino;
    private double precio;
    private int duracionDias;
    private String descripcion;

    public PaqueteTuristico(int id, String destino, double precio, int duracionDias, String descripcion) {
        this.id = id;
        this.destino = validarTexto(destino, "El destino");
        this.precio = validarPrecio(precio);
        this.duracionDias = validarDuracion(duracionDias);
        this.descripcion = validarTexto(descripcion, "La descripción");
    }

    public int getId() { return id; }
    public String getDestino() { return destino; }
    public double getPrecio() { return precio; }
    public int getDuracionDias() { return duracionDias; }
    public String getDescripcion() { return descripcion; }

    public void setDestino(String destino) { this.destino = validarTexto(destino, "El destino"); }
    public void setPrecio(double precio) { this.precio = validarPrecio(precio); }
    public void setDuracionDias(int duracionDias) { this.duracionDias = validarDuracion(duracionDias); }
    public void setDescripcion(String descripcion) { this.descripcion = validarTexto(descripcion, "La descripción"); }

    /** Devuelve una copia independiente del paquete (mismo id y mismos datos). */
    public PaqueteTuristico copiar() {
        return new PaqueteTuristico(id, destino, precio, duracionDias, descripcion);
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío.");
        }
        return valor.trim();
    }

    private static double validarPrecio(double precio) {
        if (!Double.isFinite(precio) || precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0.");
        }
        return precio;
    }

    private static int validarDuracion(int dias) {
        if (dias <= 0) {
            throw new IllegalArgumentException("La duración debe ser de al menos 1 día.");
        }
        return dias;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Destino: %s | Precio: S/ %.2f | Duración: %d días | %s",
                id, destino, precio, duracionDias, descripcion);
    }
}
