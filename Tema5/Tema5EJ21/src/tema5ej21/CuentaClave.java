/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej21;

/**
 *
 * @author darkd
 */
public class CuentaClave extends Cuenta {
    //Atributos
    private String clave;
    
    //Constructores
    //Constructor por defecto
    public CuentaClave() {
        super(); //Llama al constructor por defecto de Cuenta
        this.clave = clave;
    }
    
    //Constructor parametrizado
    public CuentaClave(String clave) {
        super(); //Saldo inincial a 0 usando el constructor vacío de Cuenta
        this.clave = clave;
    }
    
    //Constructor parametrizado completo
    public CuentaClave(float saldo, String clave) {
        super(saldo); //Pasa el estado al constructor parametrizado de Cuenta
        this.clave = clave;
    }
    
    //Getters y Setters
    public String getClave() {
        return clave;
    }
    
    public void setClave(String clave) {
        this.clave = clave;
    }
    
    //Sobreescritura del método extraer() de la superclase cuenta
    //Solo permite extraer si hay saldo suficiente; si no, no hace nada
    @Override
    public void extraer(float c) {
        if (getSaldo() >= c) {
            super.extraer(c); //Reutilizo el metodo extraer del padre
        }
    }
    
    //Sobreescritura de mostrarCuenta() reutikizando la part del padre con super
    @Override
    public void mostrarCuenta() {
        super.mostrarCuenta();
        System.out.println("Clave asociada: " + clave);
    }
    
    //Sobreescritura de toString() reutilizando el toString de la superclase
    @Override
    public String toString() {
        return super.toString() + " [Clave = " + clave + "]";
    }
    
    
    
}
