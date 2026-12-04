/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema5ej21;

import java.util.Scanner;

/**
 *
 * @author Alberto Navarro Pérez
 */
public class Tema5EJ21 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Genero el escáner
        Scanner entrada = new Scanner(System.in);

        //Declaro la cuenta a null para comprobar si se ha creado antes de operar
        CuentaClave miCuenta = null;//Ahora el objeto es de tipo CuentaClave
        int opcion;

        //El menu se repite mientras el usuario no pulse 6
        do {
            mostrarMenu();
            opcion = entrada.nextInt();
            entrada.nextLine(); //Limpio el buffer para evitar saltos al leer

            switch (opcion) {
                case 1:
                    miCuenta = crearCuentaVacia(entrada);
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

    //Método 2: Pide la clave y crea una cuentaclave con saldo 0
    public static CuentaClave crearCuentaVacia(Scanner entrada) {
        System.out.println("Introduce la clave para la cuenta: ");
        String clave = entrada.nextLine();
        
        CuentaClave nuevaCuenta = new CuentaClave(clave);
        System.out.println("Cuenta vacía creada correctamente.");
        return nuevaCuenta;
    }
    
    //Método 3: Pide saldo inicial y clave, y crea la CuentaClave con ambos datos
    public static CuentaClave crearCuentaConSaldo(Scanner entrada) {
        System.out.println("Introduce el saldo inicial de la cuenta: ");
        float saldoInicial = entrada.nextFloat();
        entrada.nextLine();
        
        System.out.println("Introduce la clave para la cuenta: ");
        String clave = entrada.nextLine();
        
        CuentaClave nuevaCuenta = new CuentaClave(saldoInicial, clave);
        System.out.println("Cuenta creada correctamente con " + nuevaCuenta.getSaldo() + " euros.");
        return nuevaCuenta;
    }

    //Método 4: Ingresa dinero reutilizando el metodo ingresar heredado de Cuenta 
    public static void realizarIngreso(CuentaClave c, Scanner entrada) {
        if (c == null) {
            System.out.println("ERROR. Primero debes crear una cuenta (opción 1 o 2)");
        } else {
            System.out.println("Introduce la cantidad a ingresar: ");
            float cantidad = entrada.nextFloat();
            entrada.nextLine();
            c.ingresar(cantidad);//Méteodo heredado de la superclase Cuenta
            System.out.println("Ingreso realizado. Nuevo aldo de: " + c.getSaldo() + " €.");
        }
    }

    //Método 5: Llama al método sobrescrito extraer() de cuentaclave
    //No umestra ningun aviso si se intenta sacar más dinero del disponible
    public static void realizarExtraccion(CuentaClave c, Scanner entrada) {
        if (c == null) {
            System.out.println("ERROR. Primero debes crear una cuenta (opción 1 o 2)");
        } else {
            System.out.println("Introduce la cantidad a sacar: ");
            float cantidad = entrada.nextFloat();
            entrada.nextLine();
            c.extraer(cantidad);//Ejecuta el extraer() sobrescrito en CuentaClave
        }
    }

    //Método 6: Muestra el saldo usando el getter heredado de la cuenta
    public static void consultarSaldo(CuentaClave c) {
        if (c == null) {
            System.out.println("ERROR, Pimero debes crear una cuenta (opción 1 o 2)");
        } else {
            System.out.println("Saldo actual de la cuenta: " + c.getSaldo() + " €.");
        }
    }
}
