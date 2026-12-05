/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @JK James
 */
public class PaqueteTuristico {
    private int id;
    private String destino;
    private double precio;
    private int duracionDias;
    private String descripcion;

    public PaqueteTuristico(int id, String destino, double precio, int duracionDias, String descripcion) {
        this.id = id;
        this.destino = destino;
        this.precio = precio;
        this.duracionDias = duracionDias;
        this.descripcion = descripcion;
    }

    public int getId() { return id; }
    public String getDestino() { return destino; }
    public double getPrecio() { return precio; }
    public int getDuracionDias() { return duracionDias; }
    public String getDescripcion() { return descripcion; }

    public void setDestino(String destino) { this.destino = destino; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setDuracionDias(int duracionDias) { this.duracionDias = duracionDias; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() {
        return String.format("ID:%d | Destino:%s | Precio: S/%.2f | Duración: %d días | %s",
                id, destino, precio, duracionDias, descripcion);
    }
}