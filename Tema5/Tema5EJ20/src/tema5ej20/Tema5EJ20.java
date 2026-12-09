/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema5ej20;

import java.util.Scanner;

/**
 *
 * @author Alberto Navarro Pérez
 */
public class Tema5EJ20 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Genero el escáner
        Scanner entrada = new Scanner(System.in);

        //Declaro la cuenta a null para comprobar si se ha creado antes de operar
        Cuenta miCuenta = null;
        int opcion;

        //El menu se repite mientras el usuario no pulse 6
        do {
            mostrarMenu();
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    miCuenta = crearCuentaVacia();
                    break;
                case 2:
                    miCuenta = crearCuentaConSaldo(entrada);
                    break;
                case 3:
                    realizarIngreso(miCuenta, entrada);
                    break;
                case 4:
                    realizarExtraccion(miCuenta, entrada);
                    break;
                case 5:
                    consultarSaldo(miCuenta);
                    break;
                case 6:
                    System.out.println("Saliendo del cajero...");
                    break;
                default:
                    System.out.println("Opción no válida. introduce un número del 1 al 6");
            }
        } while (opcion != 6);
    }

    //Metodos auxiliares
    //Metodo 1: muestra el menú del cajero por pantalla
    public static void mostrarMenu() {
        System.out.println("\n***** CAJERO AUTOMÁTICO *****");
        System.out.println("1.- Crear cuenta vacía.");
        System.out.println("2.- Crear cuenta con saldo inicial.");
        System.out.println("3.- Ingresar dinero.");
        System.out.println("4.- Sacar dinero.");
        System.out.println("5.- Ver saldo.");
        System.out.println("6.- Salir.");
        System.out.println("Por favor, elija una opción: ");
    }

    //Método 2: Crea y devuelve un objeto Cuenta con el constructor por defecto
    public static Cuenta crearCuentaVacia() {
        Cuenta nuevaCuenta = new Cuenta();
        System.out.println("Cuenta vacía creada correctamente (Saldo de: 0.0 €).");
        return nuevaCuenta;
    }

    //Método 3: Pide un saldo inicial y crea el objeto con el constructor parametrizado
    public static Cuenta crearCuentaConSaldo(Scanner entrada) {
        System.out.println("Introduce el saldo inicial de la cuenta: ");
        float saldoInicial = entrada.nextFloat();
        Cuenta nuevaCuenta = new Cuenta(saldoInicial);
        System.out.println("Cuenta creada correctamente con " + nuevaCuenta.getSaldo() + " €.");
        return nuevaCuenta;
    }

    //Método 4: Comprueba que la cuenta exista, pide la cantidad e ingresa el dinero
    public static void realizarIngreso(Cuenta c, Scanner entrada) {
        if (c == null) {
            System.out.println("ERROR. Primero debes crear una cuenta (opción 1 o 2)");
        } else {
            System.out.println("Introduce la cantidad a ingresar: ");
            float cantidad = entrada.nextFloat();
            c.ingresar(cantidad);
            System.out.println("Ingreso realizado. Nuevo aldo de: " + c.getSaldo() + " €.");
        }
    }

    //Método 5: Comprueba que la cuenta exista, pide la cantidad y extrae el dinero
    public static void realizarExtraccion(Cuenta c, Scanner entrada) {
        if (c == null) {
            System.out.println("ERROR. Primero debes crear una cuenta (opción 1 o 2)");
        } else {
            System.out.println("Introduce la cantidad a sacar: ");
            float cantidad = entrada.nextFloat();
            c.extraer(cantidad);
            System.out.println("Extracción realizada. Nuevo saldo de: " + c.getSaldo() + " €.");
        }
    }

    //Método 6: Comprueba que la cuenta exista y muestra el saldo actual
    public static void consultarSaldo(Cuenta c) {
        if (c == null) {
            System.out.println("ERROR, Pimero debes crear una cuenta (opción 1 o 2)");
        } else {
            System.out.println("Saldo actual de la cuenta: " + c.getSaldo() + " €.");
        }
    }
}
