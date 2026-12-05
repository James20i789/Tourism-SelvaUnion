/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTIL;

import java.util.Scanner;

/**
 * Lectura de datos por consola. Si el usuario escribe algo inválido,
 * vuelve a pedir el dato en lugar de cerrar el programa con un error.
 * IMPORTANTE: crear UNA sola instancia por programa (un solo Scanner sobre System.in).
 *
 * @author James Rios
 */
public class Lectura {

    private final Scanner JK = new Scanner(System.in);

    // ---------- Texto ----------
    public String cadena() {
        return JK.nextLine().trim();
    }

    public String cadena(String mensaje) {
        System.out.print(mensaje);
        return cadena();
    }

    public String cadenaMayuscula() {
        return cadena().toUpperCase();
    }

    public String cadenaMinuscula() {
        return cadena().toLowerCase();
    }

    /** Repite la pregunta hasta que se escriba algo. */
    public String cadenaNoVacia(String mensaje) {
        String texto = cadena(mensaje);
        while (texto.isEmpty()) {
            texto = cadena("  Este campo no puede estar vacío. " + mensaje);
        }
        return texto;
    }

    public char letra() {
        String texto = cadena();
        while (texto.isEmpty()) {
            texto = cadena("  Escriba una letra: ");
        }
        return texto.charAt(0);
    }

    // ---------- Enteros ----------
    public int entero() {
        while (true) {
            try {
                return Integer.parseInt(cadena());
            } catch (NumberFormatException e) {
                System.out.print("  Valor no válido. Ingrese un número entero: ");
            }
        }
    }

    public int entero(String mensaje) {
        System.out.print(mensaje);
        return entero();
    }

    public int enteroPositivo(String mensaje) {
        int valor = entero(mensaje);
        while (valor <= 0) {
            valor = entero("  Debe ser mayor que 0. " + mensaje);
        }
        return valor;
    }

    // ---------- Decimales ----------
    public double decimal() {
        while (true) {
            try {
                // Acepta "350.50" y también "350,50"
                double valor = Double.parseDouble(cadena().replace(',', '.'));
                if (Double.isFinite(valor)) {   // rechaza NaN e Infinity
                    return valor;
                }
            } catch (NumberFormatException e) {
                // cae al mensaje de abajo
            }
            System.out.print("  Valor no válido. Ingrese un número (ej. 350.50): ");
        }
    }

    public double decimal(String mensaje) {
        System.out.print(mensaje);
        return decimal();
    }

    public double decimalPositivo(String mensaje) {
        double valor = decimal(mensaje);
        while (valor <= 0) {
            valor = decimal("  Debe ser mayor que 0. " + mensaje);
        }
        return valor;
    }

    /** Cierra la entrada. Llamar UNA sola vez, al terminar el programa. */
    public void cerrar() {
        JK.close();
    }
}
