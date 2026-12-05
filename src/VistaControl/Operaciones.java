/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VistaControl;

import Model.PaqueteTuristico;
import Model.Venta;
import UTIL.Lectura;
import UTIL.Utilidades;

/**
 * Lógica de gestión de paquetes turísticos y ventas.
 * Aquí viven los datos (arreglos y contadores), así Menu solo se encarga del menú.
 *
 * @author James Rios
 */
public class Operaciones {

    private static final int MAX_PAQUETES = 100;
    private static final int MAX_VENTAS = 100;

    private final Lectura lector;
    private final PaqueteTuristico[] paquetes = new PaqueteTuristico[MAX_PAQUETES];
    private final Venta[] ventas = new Venta[MAX_VENTAS];
    private int contadorPaquetes = 0;
    private int contadorVentas = 0;
    private int siguienteId = 1;   // solo sube: un ID eliminado nunca se reutiliza

    public Operaciones(Lectura lector) {
        this.lector = lector;
    }

    // ================= GESTIÓN DE PAQUETES TURÍSTICOS =================

    public void registrarPaquete() {
        if (contadorPaquetes >= MAX_PAQUETES) {
            System.out.println("No se pueden registrar más paquetes.");
            return;
        }
        System.out.println("\n--- REGISTRAR PAQUETE ---");
        String destino = lector.cadenaNoVacia("Destino: ");
        double precio = lector.decimalPositivo("Precio (S/): ");
        int dias = lector.enteroPositivo("Duración (días): ");
        String descripcion = lector.cadenaNoVacia("Descripción: ");

        paquetes[contadorPaquetes++] = new PaqueteTuristico(siguienteId++, destino, precio, dias, descripcion);
        System.out.println("¡Paquete registrado con éxito!");
    }

    public void listarPaquetes() {
        if (contadorPaquetes == 0) {
            System.out.println("No hay paquetes registrados.");
            return;
        }
        System.out.println("\n--- PAQUETES DISPONIBLES ---");
        for (int i = 0; i < contadorPaquetes; i++) {
            System.out.println(paquetes[i]);
        }
    }

    public void actualizarPaquete() {
        if (contadorPaquetes == 0) {
            System.out.println("No hay paquetes registrados.");
            return;
        }
        listarPaquetes();
        int id = lector.entero("\nID del paquete a actualizar: ");
        PaqueteTuristico paquete = buscarPaquete(id);
        if (paquete == null) {
            System.out.println("Paquete no encontrado.");
            return;
        }
        // Se piden TODOS los datos primero; recién después se modifica el paquete.
        String destino = lector.cadenaNoVacia("Nuevo destino: ");
        double precio = lector.decimalPositivo("Nuevo precio (S/): ");
        int dias = lector.enteroPositivo("Nueva duración (días): ");
        String descripcion = lector.cadenaNoVacia("Nueva descripción: ");

        paquete.setDestino(destino);
        paquete.setPrecio(precio);
        paquete.setDuracionDias(dias);
        paquete.setDescripcion(descripcion);
        System.out.println("¡Paquete actualizado!");
    }

    public void eliminarPaquete() {
        if (contadorPaquetes == 0) {
            System.out.println("No hay paquetes registrados.");
            return;
        }
        listarPaquetes();
        int id = lector.entero("\nID del paquete a eliminar: ");
        int pos = buscarPosPaquete(id);
        if (pos == -1) {
            System.out.println("Paquete no encontrado.");
            return;
        }
        // Se corren los elementos a la izquierda para mantener el orden de registro.
        for (int i = pos; i < contadorPaquetes - 1; i++) {
            paquetes[i] = paquetes[i + 1];
        }
        paquetes[--contadorPaquetes] = null;
        System.out.println("¡Paquete eliminado!");
    }

    private int buscarPosPaquete(int id) {
        for (int i = 0; i < contadorPaquetes; i++) {
            if (paquetes[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    private PaqueteTuristico buscarPaquete(int id) {
        int pos = buscarPosPaquete(id);
        return (pos == -1) ? null : paquetes[pos];
    }

    // ================= VENTAS =================

    public void realizarVenta() {
        if (contadorVentas >= MAX_VENTAS) {
            System.out.println("No se pueden registrar más ventas.");
            return;
        }
        if (contadorPaquetes == 0) {
            System.out.println("No hay paquetes para vender.");
            return;
        }
        System.out.println("\n--- REALIZAR VENTA ---");
        String dni = lector.cadena("DNI del estudiante (8 dígitos): ");
        if (!Utilidades.esDniValido(dni)) {
            System.out.println("DNI inválido: debe tener exactamente 8 dígitos numéricos.");
            return;
        }
        if (dniYaRegistrado(dni)) {
            System.out.println("Ese DNI ya tiene una venta registrada.");
            return;
        }
        String nombre = lector.cadenaNoVacia("Nombre del estudiante: ");
        listarPaquetes();
        int idPaquete = lector.entero("\nID del paquete a comprar: ");
        PaqueteTuristico paquete = buscarPaquete(idPaquete);
        if (paquete == null) {
            System.out.println("Paquete no encontrado.");
            return;
        }
        ventas[contadorVentas++] = new Venta(dni, nombre, paquete);
        System.out.println("¡Venta registrada exitosamente!");
    }

    public void listarVentas() {
        if (contadorVentas == 0) {
            System.out.println("No hay ventas registradas.");
            return;
        }
        System.out.println("\n--- VENTAS REALIZADAS ---");
        for (int i = 0; i < contadorVentas; i++) {
            System.out.println(ventas[i]);
        }
    }

    private boolean dniYaRegistrado(String dni) {
        for (int i = 0; i < contadorVentas; i++) {
            if (ventas[i].getDniEstudiante().equals(dni)) {
                return true;
            }
        }
        return false;
    }
}
