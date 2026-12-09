/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej25;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Servidor extends Ordenador {//Pongo la herencia
    //Atributos propios

    private double tamanioMonitor;
    private String modeloTeclado;
    private String modeloRaton;

    //Constructores
    //Por defecto
    public Servidor() {
        super(); // Llama al constructor vacio de Ordenador
        this.tamanioMonitor = 0.0;
        this.modeloTeclado = "";
        this.modeloRaton = "";
    }

    //Constructor parametrizado
    public Servidor(int ram, int discoDuro, String modeloProcesador, String modeloGrafica,
            double precio, double tamanoMonitor, String modeloTeclado, String modeloRaton) {
        super(ram, discoDuro, modeloProcesador, modeloGrafica, precio); // Inicializa la parte heredada
        this.tamanioMonitor = tamanoMonitor;
        this.modeloTeclado = modeloTeclado;
        this.modeloRaton = modeloRaton;
    }
    
    //Getters y Setters proipios
    public double getTamanioMonitor() {
        return tamanioMonitor;
    }

    public void setTamanioMonitor(double tamanioMonitor) {
        this.tamanioMonitor = tamanioMonitor;
    }

    public String getModeloTeclado() {
        return modeloTeclado;
    }

    public void setModeloTeclado(String modeloTeclado) {
        this.modeloTeclado = modeloTeclado;
    }

    public String getModeloRaton() {
        return modeloRaton;
    }

    public void setModeloRaton(String modeloRaton) {
        this.modeloRaton = modeloRaton;
    }
    
    // Sobrescribe mostrarOrdenador() reutilizando primero la parte de la superclase
    @Override
    public void mostrarOrdenador() {
        super.mostrarOrdenador();
        System.out.println("Tamano del monitor: " + this.tamanioMonitor + " pulgadas");
        System.out.println("Modelo de teclado: " + this.modeloTeclado);
        System.out.println("Modelo de raton: " + this.modeloRaton);
    }

    // Sobrescribe toString() reutilizando el de la superclase
    @Override
    public String toString() {
        return super.toString() + " [Monitor=" + tamanioMonitor + "\", Teclado="
                + modeloTeclado + ", Raton=" + modeloRaton + "]";
    }

    void establecerModeloRaton(String pedirModeloRaton) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerModeloTeclado(String pedirModeloTeclado) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerTamanoMonitor(double pedirTamanioPantalla) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerPrecio(double pedirPrecio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerModeloGrafica(String pedirModeloGrafica) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerModeloProcesador(String pedirModeloProcesador) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerDiscoDuro(int pedirDiscoDuro) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerRam(int pedirRam) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
