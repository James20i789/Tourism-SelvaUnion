/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VistaControl;

import UTIL.Lectura;

/**
 * Login y menú principal de Union Selva Travel.
 *
 * @author James Rios
 */
public class Menu {

    private static final String USUARIO = "James";
    private static final String CLAVE = "unionselva";
    private static final int MAX_INTENTOS = 3;

    private final Lectura lector = new Lectura();          // ÚNICA lectura de todo el programa
    private final Operaciones op = new Operaciones(lector);

    // Login. Entrada al sistema
    public void validar() {
        int intentos = 0;
        boolean acceso = false;

        while (!acceso && intentos < MAX_INTENTOS) {
            System.out.print("USER: ");
            String user = lector.cadena();
            System.out.print("PASSWORD: ");
            String pass = lector.cadena();

            if (USUARIO.equals(user) && CLAVE.equals(pass)) {
                acceso = true;
            } else {
                intentos++;
                System.out.println(" ------ |CREDENCIALES INCORRECTAS| ------- ");
                if (intentos < MAX_INTENTOS) {
                    System.out.println(" Intentos restantes: " + (MAX_INTENTOS - intentos));
                }
            }
        }

        if (acceso) {
            System.out.println("\n" + "><".repeat(31));
            System.out.println("                |BIENVENIDO A UNION SELVA TRAVEL|");
            System.out.println("><".repeat(31));
            System.out.println(" |USUARIO| " + USUARIO);
            menuPrincipal();
        } else {
            System.out.println("------ ACCESO DENEGADO: Programa finalizado. ------");
        }
        lector.cerrar();   // se cierra una sola vez, al final
    }

    private void menuPrincipal() {
        int opcion;
        do {
            System.out.println("\n" + "=".repeat(45));
            System.out.println("               MENU PRINCIPAL");
            System.out.println("=".repeat(45));
            System.out.println("1. Registrar Paquete Turístico");
            System.out.println("2. Ver Paquetes Turísticos");
            System.out.println("3. Actualizar Paquete");
            System.out.println("4. Eliminar Paquete");
            System.out.println("5. Realizar Venta");
            System.out.println("6. Ver Ventas");
            System.out.println("7. Salir");
            opcion = lector.entero("Seleccione una opción [1-7]: ");

            switch (opcion) {
                case 1 -> op.registrarPaquete();
                case 2 -> op.listarPaquetes();
                case 3 -> op.actualizarPaquete();
                case 4 -> op.eliminarPaquete();
                case 5 -> op.realizarVenta();
                case 6 -> op.listarVentas();
                case 7 -> System.out.println(" ---------- |MUCHAS GRACIAS POR USAR EL SISTEMA. HASTA LUEGO| ------");
                default -> System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 7);
    }
}
