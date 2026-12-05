/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VistaControl;

/**
 * Validaciones reutilizables.
 *
 * @author James Rios
 */
public class Utilidades {

    private Utilidades() { }

    /** Un DNI peruano válido tiene exactamente 8 dígitos. */
    public static boolean esDniValido(String dni) {
        return dni != null && dni.matches("\\d{8}");
    }
}