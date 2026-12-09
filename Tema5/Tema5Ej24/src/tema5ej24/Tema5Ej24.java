/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema5ej24;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Tema5Ej24 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Creo un productoFresco usando el constructor parametrizado
        ProductoFresco fresco = new ProductoFresco("20/12/2026", 101, "09/12/2026", "Espania");

        //Creo un ProductoRefrigerado usando el constructor parametrizado
        ProductoRefrigerado refrigerado = new ProductoRefrigerado("15/01/2027", 205, "OSA-4589");

        //Creo un ProductoCongelado con el por defecto y relleno con setters
        ProductoCongelado congelado = new ProductoCongelado();
        congelado.setFechaCaducidad("30/11/2027"); // Setter heredado de Producto
        congelado.setNumeroLote(309);              // Setter heredado de Producto
        congelado.setTemperaturaRecomendada(-18.5); // Setter propio de ProductoCongelado 

        //Muestro los datos de cada objeto usando metodos sobrecargados
        mostrarFicha(fresco);
        mostrarFicha(refrigerado);
        mostrarFicha(congelado);

        //Muestro usando los toString()
        System.out.println("\n****** RESUMEN CON toString() ******");
        System.out.println(fresco.toString());
        System.out.println(refrigerado.toString());
        System.out.println(congelado.toString());
    } 
    
        //Metodos auxiliares
        
        // Variante 1: recibe un ProductoFresco
    public static void mostrarFicha(ProductoFresco p) {
        System.out.println("\n--- PRODUCTO FRESCO ---");
        p.mostrarInformacion();
    }

    // Variante 2: mismo nombre, distinto tipo de parametro (ProductoRefrigerado)
    public static void mostrarFicha(ProductoRefrigerado p) {
        System.out.println("\n--- PRODUCTO REFRIGERADO ---");
        p.mostrarInformacion();
    }

    // Variante 3: mismo nombre, distinto tipo de parametro (ProductoCongelado)
    public static void mostrarFicha(ProductoCongelado p) {
        System.out.println("\n--- PRODUCTO CONGELADO ---");
        p.mostrarInformacion();
    }
}

