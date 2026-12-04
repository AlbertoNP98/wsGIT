/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej18;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Numero {

    //Atributos
    private int valor;

    //Constructores
    //Constructor por defecto
    public Numero() {
        this.valor = 0;
    }

    //Constructor parametrizado
    public Numero(int valor) {
        this.valor = valor;
    }

    //Getters y Setters
    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }
    
    //Otros métodos
    //Mostrar numero
    public void mostrarNumero() {
        System.out.println("Valor: " + valor);
    }
    
    //toString
    @Override
    public String toString() {
        return "Numero: " + valor;
    }
}
