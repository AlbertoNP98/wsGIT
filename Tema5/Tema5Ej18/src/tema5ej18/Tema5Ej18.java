/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema5ej18;

import java.util.Scanner;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Tema5Ej18 {

    // Método 1: Pide un número al usuario y devuelve el objeto Numero creado con el constructor
    public static Numero pedirNumero(Scanner entrada, int orden) {
        System.out.print("Introduce el número " + orden + ": ");
        int dato = entrada.nextInt();
        return new Numero(dato);
    }

    // Método 2: Imprime las opciones del menú por pantalla
    public static void mostrarMenu() {
        System.out.println("\n****** MENÚ DE OPERACIONES ******");
        System.out.println("1.- Sumar los números.");
        System.out.println("2.- Restar los números.");
        System.out.println("3.- Multiplicar los números.");
        System.out.println("4.- Dividir los números.");
        System.out.println("5.- Salir del programa.");
        System.out.print("Elige una opción: ");
    }

    // Método 3: Suma los valores de los dos objetos
    public static void sumar(Numero n1, Numero n2) {
        int resultado = n1.getValor() + n2.getValor();
        System.out.println("Resultado de la suma: " + n1.getValor() + " + " + n2.getValor() + " = " + resultado);
    }

    // Método 4: Resta los valores de los dos objetos
    public static void restar(Numero n1, Numero n2) {
        int resultado = n1.getValor() - n2.getValor();
        System.out.println("Resultado de la resta: " + n1.getValor() + " - " + n2.getValor() + " = " + resultado);
    }

    // Método 5: Multiplica los valores de los dos objetos
    public static void multiplicar(Numero n1, Numero n2) {
        int resultado = n1.getValor() * n2.getValor();
        System.out.println("Resultado de la multiplicación: " + n1.getValor() + " * " + n2.getValor() + " = " + resultado);
    }

    // Método 6: Divide los valores controlando la división entre 0 con try-catch
    public static void dividir(Numero n1, Numero n2) {
        try {
            // Al ser enteros (int), dividir entre 0 lanza la excepción ArithmeticException
            int resultado = n1.getValor() / n2.getValor();
            System.out.println("Resultado de la división: " + n1.getValor() + " / " + n2.getValor() + " = " + resultado);
        } catch (ArithmeticException e) {
            // Si el segundo número es 0, capturamos el fallo y el programa no se rompe
            System.out.println("ERROR: No se puede dividir entre 0.");
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // 1. Pedimos los dos números y creamos los dos objetos con el constructor parametrizado
        Numero num1 = pedirNumero(entrada, 1);
        Numero num2 = pedirNumero(entrada, 2);

        int opcion;

        // 2. Bucle do-while: se repite mientras el usuario no pulse 5
        do {
            mostrarMenu();
            opcion = entrada.nextInt();

            // 3. Elegimos la operación según la opción introducida
            switch (opcion) {
                case 1:
                    sumar(num1, num2);
                    break;
                case 2:
                    restar(num1, num2);
                    break;
                case 3:
                    multiplicar(num1, num2);
                    break;
                case 4:
                    dividir(num1, num2);
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Introduce un número del 1 al 5.");
            }

        } while (opcion != 5);
    }
}
