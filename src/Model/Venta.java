/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Usuario
 */
public class Venta {
    private String dniEstudiante;
    private PaqueteTuristico paquete;
    private String nombreEstudiante;

    public Venta(String dniEstudiante, String nombreEstudiante, PaqueteTuristico paquete) {
        this.dniEstudiante = dniEstudiante;
        this.paquete = paquete;
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getDniEstudiante() { return dniEstudiante; }
    public PaqueteTuristico getPaquete() { return paquete; }
    public String getNombreEstudiante() { return nombreEstudiante; }

    @Override
    public String toString() {
        return String.format("DNI: %s | Nombre: %s | %s", dniEstudiante, nombreEstudiante, paquete.toString());
    }
}
    
