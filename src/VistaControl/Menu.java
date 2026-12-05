/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VistaControl;

import Model.PaqueteTuristico;
import Model.Venta;
import UTIL.Lectura;
import VistaControl.Operaciones;
/**
 *
 * @JK James
 */
public class Menu {
    private static Lectura JK = new Lectura();
    private static Operaciones op = new Operaciones();
    private static int intentos = 0;
    private static boolean acceso = false;
    private static final int MAX_PAQUETES = 100;
    private static final int MAX_VENTAS = 100;
    private PaqueteTuristico[] paquetes = new PaqueteTuristico[MAX_PAQUETES];
    private Venta[] ventas = new Venta[MAX_VENTAS];
    private int contadorPaquetes = 0;
    private int contadorVentas = 0;

    
    //Login situation. Entrada
    public static void validar() {
        do {
            System.out.print("USER: ");
            String user = JK.cadena();
            System.out.print("PASSWORD: ");
            String pass = JK.cadena();
            if (user.equals("James") && pass.equals("unionselva")) {
                acceso = true;
                System.out.println("\n><><><><><><><><><><><><><><><><><><><><><><><><><><><><><><><>");
                System.out.println("                  |BIENVENIDO A UNION SELVA TRAVEL|                ");
                System.out.println("><><><><><><><><><><><><><><><><><><><><><><><><><><><><><><><><>");
                System.out.println("-----------------------------------------------------------------------");
                System.out.println(" |USUARIO| " + user);
                menu_opcion_principal();
                break;
            } else {
                System.out.println(" ------ |CREDENCIALES INCORRECTAS| ------- ");
                intentos++;
            }
        } while (intentos < 3);

        if (!acceso) {
            System.out.println("------ ACCESO DENEGADO: Programa finalizado. ------");
            JK.cerrar();
        }
    }
    public static void menu_opcion_principal() {
        int opcion;
        do {
            System.out.println("\n=============================================");
            System.out.println(" -------------- MENU PRINCIPAL ------------ ");
            System.out.println("==============================================");
             System.out.println("1. Registrar Paquete Turístico");
            System.out.println("2. Ver Paquetes Turísticos");
            System.out.println("3. Actualizar Paquete");
            System.out.println("4. Eliminar Paquete");
            System.out.println("5. Realizar Venta");
            System.out.println("6. Ver Ventas");
            System.out.println("7. Salir");
            System.out.print("Opción: ");
            System.out.println("  MAIN MENU SELECTION   |1-7|: ");
            opcion = JK.entero();

            switch (opcion) {
                case 1:
                    op.registrarPaquete();
                    break;
                case 2:
                    op.listarPaquetes();
                    break;
                case 3:
                    op.actualizarPaquete();
                    break;
                case 4:
                    op.eleminarPaquete();
                    break;
                case 5:
                    op.realizarVenta();
                    break;
                case 6:
                    op.listarVentas();
                    break;
                case 7:
                    System.out.println(" ---------- |MUCHAS GRACIAS POR USAR EL SISTEMA. HASTA LUEGO| ------");
                    break;
                default:
                    System.out.println("Opción no válida. Intentar nuevamente.");
                    Menu.JK.cerrar();
            }
        } while (opcion != 7);
}
    
}

