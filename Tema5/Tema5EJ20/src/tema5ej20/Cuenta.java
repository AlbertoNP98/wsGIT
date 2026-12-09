/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej20;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Cuenta {
    //Atributos
    private float saldo;
    
    //Constructores
    //Constructor por defecto
    public Cuenta() {
        this.saldo = 0;
    }
    
    //Constructor parametrizado
    public Cuenta(float saldo) {
        this.saldo = saldo;
    }
    
    //Getters y Setters
    public float getSaldo() {
        return saldo;
    }
    
    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
    
    //Otros métodos
    //Agregar al saldo de la cuenta la cantidad recibida
    public void ingresar(float c) {
        this.saldo += c;
    }
    
    //Descontar del saldo la cantidad recibida
    public void extraer(float c) {
        this.saldo -= c;
    }
    
    //Mostrar cuenta (méteodo estándar)
    public void mostrarCuenta() {
        System.out.println("Saldo actual: " + saldo + " €.");
    }
    
    //Método toString
    @Override
    public String toString() {
        return "Cuenta [Saldo actual = " + saldo + " €]";
    }
}
