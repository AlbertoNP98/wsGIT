/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema5ej25;

import java.util.Scanner;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Tema5Ej25 {

    /**
     * @param args the command line arguments
     */
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            //Creo 2 objetos Servidor mediante el constructor parametrizado
            Servidor s1 = crearServidorParametrizado(entrada, 1);
            Servidor s2 = crearServidorParametrizado(entrada, 2);

            //Creo 2 objetos Portatil mediante el constructor parametrizado
            Portatil p1 = crearPortatilParametrizado(entrada, 1);
            Portatil p2 = crearPortatilParametrizado(entrada, 2);

            //Creo 1 objeto Servidor con constructor por defecto y rellenamos con establecer
            Servidor s3 = crearServidorPorDefecto(entrada, 3);

            //Creo 1 objeto Portatil con constructor por defecto y rellenamos con establecer
            Portatil p3 = crearPortatilPorDefecto(entrada, 3);

            //Muestro los datos de los 6 objetos creados usando metodos sobrecargados
            System.out.println("       LISTADO DE LOS 6 EQUIPOS CREADOS       ");

            mostrarEquipo(s1, "SERVIDOR 1 (Constructor parametrizado)");
            mostrarEquipo(s2, "SERVIDOR 2 (Constructor parametrizado)");
            mostrarEquipo(s3, "SERVIDOR 3 (Constructor por defecto + establecer)");

            mostrarEquipo(p1, "PORTATIL 1 (Constructor parametrizado)");
            mostrarEquipo(p2, "PORTATIL 2 (Constructor parametrizado)");
            mostrarEquipo(p3, "PORTATIL 3 (Constructor por defecto + establecer)");
        }

        //Metodos de creacion de objetos
        //Creo un servidor pidiendo los datos y usando el constructor parametrizado
        public static Servidor crearServidorParametrizado(Scanner entrada, int num) {
            System.out.println("\n=== DATOS DEL SERVIDOR " + num + " (Constructor parametrizado) ===");
            int ram = pedirRam(entrada);
            int disco = pedirDiscoDuro(entrada);
            String procesador = pedirModeloProcesador(entrada);
            String grafica = pedirModeloGrafica(entrada);
            double precio = pedirPrecio(entrada);
            double monitor = pedirTamanioPantalla(entrada);
            String teclado = pedirModeloTeclado(entrada);
            String raton = pedirModeloRaton(entrada);

            return new Servidor(ram, disco, procesador, grafica, precio, monitor, teclado, raton);
        }

        //Creo un Servidor con el constructor por defecto y asigna valores con establecer
        public static Servidor crearServidorPorDefecto(Scanner entrada, int num) {
            System.out.println("\n=== DATOS DEL SERVIDOR " + num + " (Constructor por defecto + establecer) ===");
            Servidor s = new Servidor();

            // Metodos establecer... heredados de la superclase Ordenador
            s.establecerRam(pedirRam(entrada));
            s.establecerDiscoDuro(pedirDiscoDuro(entrada));
            s.establecerModeloProcesador(pedirModeloProcesador(entrada));
            s.establecerModeloGrafica(pedirModeloGrafica(entrada));
            s.establecerPrecio(pedirPrecio(entrada));

            // Metodos establecer... propios de la subclase Servidor
            s.establecerTamanoMonitor(pedirTamanioPantalla(entrada));
            s.establecerModeloTeclado(pedirModeloTeclado(entrada));
            s.establecerModeloRaton(pedirModeloRaton(entrada));

            return s;
        }

        //Creo un Portatil pidiendo todos los datos y usando el constructor parametrizado
        public static Portatil crearPortatilParametrizado(Scanner entrada, int num) {
            System.out.println("\n=== DATOS DEL PORTATIL " + num + " (Constructor parametrizado) ===");
            int ram = pedirRam(entrada);
            int disco = pedirDiscoDuro(entrada);
            String procesador = pedirModeloProcesador(entrada);
            String grafica = pedirModeloGrafica(entrada);
            double precio = pedirPrecio(entrada);
            String marca = pedirMarca(entrada);
            double pantalla = pedirTamanioPantalla(entrada);
            double peso = pedirPeso(entrada);

            return new Portatil(marca, pantalla, peso, ram, disco, procesador, grafica, precio);
        }

        //Creo un Portatil con constructor por defecto y asigna valores con establecer...
        public static Portatil crearPortatilPorDefecto(Scanner entrada, int num) {
            System.out.println("\n=== DATOS DEL PORTATIL " + num + " (Constructor por defecto + establecer) ===");
            Portatil p = new Portatil();

            // Metodos establecer... heredados de la superclase Ordenador
            p.establecerRam(pedirRam(entrada));
            p.establecerDiscoDuro(pedirDiscoDuro(entrada));
            p.establecerModeloProcesador(pedirModeloProcesador(entrada));
            p.establecerModeloGrafica(pedirModeloGrafica(entrada));
            p.establecerPrecio(pedirPrecio(entrada));

            // Metodos establecer... propios de la subclase Portatil
            p.establecerMarca(pedirMarca(entrada));
            p.establecerTamanoPantalla(pedirTamanioPantalla(entrada));
            p.establecerPeso(pedirPeso(entrada));

            return p;
        }

        //Metodos estáticos de peticion y validacion de datos
        public static int pedirRam(Scanner entrada) {
            int ram;
            do {
                System.out.print("Cantidad de memoria RAM (GB): ");
                ram = entrada.nextInt();
                entrada.nextLine(); // Limpiamos buffer
                if (ram <= 0) {
                    System.out.println("ERROR: La RAM debe ser mayor que 0.");
                }
            } while (ram <= 0);
            return ram;
        }

        //Controla que la capacidad del disco duro sea multiplo de 5 (y mayor que 0)
        public static int pedirDiscoDuro(Scanner entrada) {
            int disco;
            do {
                System.out.print("Capacidad del disco duro en GB (multiplo de 5): ");
                disco = entrada.nextInt();
                entrada.nextLine(); // Limpiamos buffer
                if (disco <= 0 || disco % 5 != 0) {
                    System.out.println("ERROR: La capacidad del disco duro debe ser un multiplo de 5.");
                }
            } while (disco <= 0 || disco % 5 != 0);
            return disco;
        }

        // Permite elegir el modelo de procesador entre una lista cerrada
        public static String pedirModeloProcesador(Scanner entrada) {
            int opcion;
            do {
                System.out.println("Elige el modelo de procesador:");
                System.out.println("  1.- Intel Core i5");
                System.out.println("  2.- Intel Core i7");
                System.out.println("  3.- Intel Core i9");
                System.out.println("  4.- AMD Ryzen 5");
                System.out.println("  5.- AMD Ryzen 7");
                System.out.print("Opcion (1-5): ");
                opcion = entrada.nextInt();
                entrada.nextLine(); // Limpiamos buffer

                if (opcion < 1 || opcion > 5) {
                    System.out.println("ERROR: Opcion no valida. Elige un numero del 1 al 5.");
                }
            } while (opcion < 1 || opcion > 5);

            switch (opcion) {
                case 1:
                    return "Intel Core i5";
                case 2:
                    return "Intel Core i7";
                case 3:
                    return "Intel Core i9";
                case 4:
                    return "AMD Ryzen 5";
                default:
                    return "AMD Ryzen 7";
            }
        }

        public static String pedirModeloGrafica(Scanner entrada) {
            System.out.print("Modelo de tarjeta grafica: ");
            return entrada.nextLine();
        }

        // Controla que el precio sea siempre mayor que 0
        public static double pedirPrecio(Scanner entrada) {
            double precio;
            do {
                System.out.print("Precio (euros): ");
                precio = entrada.nextDouble();
                entrada.nextLine(); // Limpiamos buffer
                if (precio <= 0) {
                    System.out.println("ERROR: El precio debe ser mayor que 0.");
                }
            } while (precio <= 0);
            return precio;
        }

        // Controla que el tamano del monitor del Servidor sea mayor que 14
        public static double pedirTamanoMonitor(Scanner entrada) {
            double monitor;
            do {
                System.out.print("Tamano del monitor en pulgadas (mayor que 14): ");
                monitor = entrada.nextDouble();
                entrada.nextLine(); // Limpiamos buffer
                if (monitor <= 14) {
                    System.out.println("ERROR: El tamano del monitor debe ser mayor que 14 pulgadas.");
                }
            } while (monitor <= 14);
            return monitor;
        }

        public static String pedirModeloTeclado(Scanner entrada) {
            System.out.print("Modelo de teclado: ");
            return entrada.nextLine();
        }

        public static String pedirModeloRaton(Scanner entrada) {
            System.out.print("Modelo de raton: ");
            return entrada.nextLine();
        }

        public static String pedirMarca(Scanner entrada) {
            System.out.print("Marca del portatil: ");
            return entrada.nextLine();
        }

        public static double pedirTamanoPantalla(Scanner entrada) {
            double pantalla;
            do {
                System.out.print("Tamano de pantalla en pulgadas: ");
                pantalla = entrada.nextDouble();
                entrada.nextLine(); // Limpiamos buffer
                if (pantalla <= 0) {
                    System.out.println("ERROR: El tamano de pantalla debe ser mayor que 0.");
                }
            } while (pantalla <= 0);
            return pantalla;
        }

        public static double pedirPeso(Scanner entrada) {
            double peso;
            do {
                System.out.print("Peso del portatil (kg): ");
                peso = entrada.nextDouble();
                entrada.nextLine(); // Limpiamos buffer
                if (peso <= 0) {
                    System.out.println("ERROR: El peso debe ser mayor que 0.");
                }
            } while (peso <= 0);
            return peso;
        }

        //Muestro los equipos
        //1. recibe un objeto Servidor
        public static void mostrarEquipo(Servidor s, String titulo) {
            System.out.println("\n--- " + titulo + " ---");
            s.mostrarOrdenador();
        }

        //2. mismo nombre, distinto tipo de parametro (Portatil)
        public static void mostrarEquipo(Portatil p, String titulo) {
            System.out.println("\n--- " + titulo + " ---");
            p.mostrarOrdenador();
        }

    private static double pedirTamanioPantalla(Scanner entrada) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    }
