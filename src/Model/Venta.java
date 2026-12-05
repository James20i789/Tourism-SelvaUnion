/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Scanner;

/**
 * Venta de un paquete turístico a un estudiante.
 * Guarda una COPIA del paquete: si luego se actualiza o elimina el paquete,
 * la venta conserva los datos con los que se vendió.
 *
 * @author James Rios
 */
public class Venta {

    private final String dniEstudiante;
    private final String nombreEstudiante;
    private final PaqueteTuristico paquete;

    public Venta(String dniEstudiante, String nombreEstudiante, PaqueteTuristico paquete) {
        if (dniEstudiante == null || dniEstudiante.isBlank()) {
            throw new IllegalArgumentException("El DNI no puede estar vacío.");
        }
        if (nombreEstudiante == null || nombreEstudiante.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (paquete == null) {
            throw new IllegalArgumentException("La venta necesita un paquete.");
        }
        this.dniEstudiante = dniEstudiante.trim();
        this.nombreEstudiante = nombreEstudiante.trim();
        this.paquete = paquete.copiar();
    }

    public String getDniEstudiante() { return dniEstudiante; }
    public String getNombreEstudiante() { return nombreEstudiante; }
    public PaqueteTuristico getPaquete() { return paquete.copiar(); }

    @Override
    public String toString() {
        return String.format("DNI: %s | Nombre: %s | %s", dniEstudiante, nombreEstudiante, paquete);
    }
}
