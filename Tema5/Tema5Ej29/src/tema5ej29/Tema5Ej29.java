/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema5ej29;

import java.util.Scanner;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Tema5Ej29 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); //Genero el escaner
        //Creo los 3 objetos de Examen pidiendo y validando los datos al usuario
        Examen ex1 = crearExamen(entrada, 1);
        Examen ex2 = crearExamen(entrada, 2);
        Examen ex3 = crearExamen(entrada, 3);
        
        //Muestro la informacion de los 3 examenes creados
        System.out.println("\n****** LISTADO DE EXAMENES CREADOS ******");
        System.out.println("\n--- EXAMEN 1 ---");
        ex1.mostrarExamen();

        System.out.println("\n--- EXAMEN 2 ---");
        ex2.mostrarExamen();

        System.out.println("\n--- EXAMEN 3 ---");
        ex3.mostrarExamen();
    }
    
    //Metodos auxiliares
    //1: Pide todos los datos de un examen y lo construye con el constructor parametrizado
    public static Examen crearExamen(Scanner entrada, int numExamen) {
        System.out.println("\n=== DATOS DEL EXAMEN " + numExamen + " ===");

        System.out.print("Nombre de la asignatura: ");
        String asignatura = entrada.nextLine();

        System.out.print("Aula: ");
        String aula = entrada.nextLine();

        String fecha = pedirFecha(entrada);
        String hora = pedirHora(entrada);

        entrada.nextLine(); // Limpiamos el buffer tras los nextInt() para el siguiente examen

        return new Examen(asignatura, aula, fecha, hora);
    }

    //2: Pide dia, mes y anio validados y monta el String con formato dd/mm/aaaa
    public static String pedirFecha(Scanner entrada) {
        int dia = pedirDia(entrada);
        int mes = pedirMes(entrada);
        int anio = pedirAnio(entrada);

        String diaTexto = (dia < 10) ? "0" + dia : "" + dia;
        String mesTexto = (mes < 10) ? "0" + mes : "" + mes;

        return diaTexto + "/" + mesTexto + "/" + anio;
    }

    //3: Pide horas y minutos validados y monta el String con formato hh:mm
    public static String pedirHora(Scanner entrada) {
        int horas = pedirHoras(entrada);
        int minutos = pedirMinutos(entrada);

        String horasTexto = (horas < 10) ? "0" + horas : "" + horas;
        String minutosTexto = (minutos < 10) ? "0" + minutos : "" + minutos;

        return horasTexto + ":" + minutosTexto;
    }

    //4: Valida que el dia este entre 1 y 31
    public static int pedirDia(Scanner entrada) {
        int dia;
        do {
            System.out.print("Introduce el dia (1-31): ");
            dia = entrada.nextInt();
            if (dia < 1 || dia > 31) {
                System.out.println("ERROR: El dia debe estar entre 1 y 31.");
            }
        } while (dia < 1 || dia > 31);
        return dia;
    }

    //5: Valida que el mes este entre 1 y 12
    public static int pedirMes(Scanner entrada) {
        int mes;
        do {
            System.out.print("Introduce el mes (1-12): ");
            mes = entrada.nextInt();
            if (mes < 1 || mes > 12) {
                System.out.println("ERROR: El mes debe estar entre 1 y 12.");
            }
        } while (mes < 1 || mes > 12);
        return mes;
    }

    //6: Valida que el año este entre 1900 y 2016
    public static int pedirAnio(Scanner entrada) {
        int anio;
        do {
            System.out.print("Introduce el anio (1900-2016): ");
            anio = entrada.nextInt();
            if (anio < 1900 || anio > 2026) {
                System.out.println("ERROR: El anio debe estar entre 1900 y 2016.");
            }
        } while (anio < 1900 || anio > 2016);
        return anio;
    }

    //7: Valida que la hora este entre 0 y 23
    public static int pedirHoras(Scanner entrada) {
        int horas;
        do {
            System.out.print("Introduce la hora (0-23): ");
            horas = entrada.nextInt();
            if (horas < 0 || horas > 23) {
                System.out.println("ERROR: La hora debe estar entre 0 y 23.");
            }
        } while (horas < 0 || horas > 23);
        return horas;
    }

    //8: Valida que el minuto este entre 0 y 60 (segun pide el enunciado)
    public static int pedirMinutos(Scanner entrada) {
        int minutos;
        do {
            System.out.print("Introduce los minutos (0-60): ");
            minutos = entrada.nextInt();
            if (minutos < 0 || minutos > 60) {
                System.out.println("ERROR: Los minutos deben estar entre 0 y 60.");
            }
        } while (minutos < 0 || minutos > 60);
        return minutos;
    }
}
