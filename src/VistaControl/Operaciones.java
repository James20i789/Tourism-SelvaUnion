/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VistaControl;
import UTIL.Lectura;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class Operaciones {
    static Lectura JK = new Lectura();
    static Scanner sc = new Scanner(System.in);

    // GESTIÓN DE PAQUETES TURISTICOS
    public static void registrarPaquete() {
        if (contadorPaquetes >= MAX_PAQUETES) {
            System.out.println("No se pueden registrar más paquetes.");
            return;
        }
        int id = contadorPaquetes + 1;
        System.out.print("Destino: ");
        String destino = sc.nextLine();
        System.out.print("Precio (S/): ");
        double precio = Utilidades.leerDouble(sc);
        System.out.print("Duración (días): ");
        int dias = Utilidades.leerEntero(sc);
        System.out.print("Descripción: ");
        String descripcion = sc.nextLine();

        paquetes[contadorPaquetes++] = new PaqueteTuristico(id, destino, precio, dias, descripcion);
        System.out.println("¡Paquete registrado con éxito!");
    }

    public static void listarPaquetes() {
        if (contadorPaquetes == 0) {
            System.out.println("No hay paquetes registrados.");
            return;
        }
        System.out.println("\n--- PAQUETES DISPONIBLES ---");
        for (int i = 0; i < contadorPaquetes; i++)
            System.out.println(paquetes[i]);
    }
}
    public static void actualizarPaquete() {
        listarPaquetes();
        Scanner sc = new Scanner(System.in);
        System.out.print("ID del paquete a actualizar: ");
        int id = Utilidades.leerEntero(sc);
        PaqueteTuristico paquete = buscarPaquete(id);
        if (paquete == null) {
            System.out.println("Paquete no encontrado.");
            return;
        }
        System.out.print("Nuevo destino: ");
        paquete.setDestino(sc.nextLine());
        System.out.print("Nuevo precio (S/): ");
        paquete.setPrecio(Utilidades.leerDouble(sc));
        System.out.print("Nueva duración (días): ");
        paquete.setDuracionDias(Utilidades.leerEntero(sc));
        System.out.print("Nueva descripción: ");
        paquete.setDescripcion(sc.nextLine());
        System.out.println("¡Paquete actualizado!");
}

    public static void eliminarPaquete() {
        listarPaquetes();
        Scanner sc = new Scanner(System.in);
        System.out.print("ID del paquete a eliminar: ");
        int id = Utilidades.leerEntero(sc);
        int pos = buscarPosPaquete(id);
        if (pos == -1) {
            System.out.println("Paquete no encontrado.");
            return;
        }
        paquetes[pos] = paquetes[contadorPaquetes-1];
        paquetes[contadorPaquetes-1] = null;
        contadorPaquetes--;
        System.out.println("¡Paquete eliminado!");
    }

    private PaqueteTuristico buscarPaquete(int id) {
        for (int i = 0; i < contadorPaquetes; i++)
            if (paquetes[i].getId() == id)
                return paquetes[i];
        return null;
    }
    private int buscarPosPaquete(int id) {
        for (int i = 0; i < contadorPaquetes; i++)
            if (paquetes[i].getId() == id)
                return i;
        return -1;
    }

    // Ventas
    public static void realizarVenta(Scanner sc) {
        if (contadorVentas >= MAX_VENTAS) {
            System.out.println("No se pueden registrar más ventas.");
            return;
        }
        if (contadorPaquetes == 0) {
            System.out.println("No hay paquetes para vender.");
            return;
        }
        System.out.print("Ingrese DNI del estudiante: ");
        String dni = sc.nextLine();
        if (!Utilidades.validarDNI(dni, ventas, contadorVentas)) {
            System.out.println("DNI inválido o ya registrado en una venta.");
            return;
        }
        System.out.print("Ingrese nombre del estudiante: ");
        String nombre = sc.nextLine();
        listarPaquetes();
        System.out.print("Ingrese ID del paquete a comprar: ");
        int idPaquete = Utilidades.leerEntero(sc);
        PaqueteTuristico p = buscarPaquete(idPaquete);
        if (p == null) {
            System.out.println("Paquete no encontrado.");
            return;
        }
        ventas[contadorVentas++] = new Venta(dni, nombre, p);
        System.out.println("¡Venta registrada exitosamente!");
    }

    public static void listarVentas() {
        if (contadorVentas == 0) {
            System.out.println("No hay ventas registradas.");
            return;
        }
        System.out.println("\n--- VENTAS REALIZADAS ---");
        for (int i = 0; i < contadorVentas; i++)
            System.out.println(ventas[i]);
    } 

    


