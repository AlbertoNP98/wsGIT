/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema5ej19;

import java.util.Scanner;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Tema5Ej19 {

    /**
     * @param args the command line arguments
     */
    
    //Metodo 1: Pide los datos por teclado y devuelve el objeto Empleado creado con el constructor
    public static Empleado crearEmpleado(Scanner entrada, int numEmpleado) {
        System.out.println("DATOS DEL EMPLEADO " + numEmpleado);
        
        System.out.println("Nombre: ");
        String nombre = entrada.nextLine();
        
        System.out.println("Horas trabajadas: ");
        int horas = entrada.nextInt();
        
        System.out.println("Tarifa por hora: ");
        double tarifa = entrada.nextDouble();
        entrada.nextLine();
        
        //Creo el objeto pasando la informacion del usuario al constructor parametrizado
        return new Empleado(nombre, horas, tarifa);
    }
    
    //Metodo 2: Recibe un objeto Empleado, determina su sueldo bruto y lo muestra por pantalla
    public static void calcularYMostrarSueldo(Empleado emp) {
        double sueldoBruto;
        
        //Si trabajó 40 hroas o menos, se pagan a tarifa normal
        if (emp.getHoras() < 40) {
            sueldoBruto = emp.getHoras() * emp.getTarifa();
            
        } else {
            //Las primeras 40 horasvan a tarifa normal , el resto a tarifa y media 
            int horasExtra = emp.getHoras() - 40;
            double pagoNormal = 40 * emp.getTarifa();
            double pagoExtra = horasExtra * (emp.getTarifa() * 1.5);
            sueldoBruto = pagoNormal + pagoExtra;
        }
        
        System.out.println(emp.getNombre() + " trabajó " +emp.getHoras()
                + " horas, cobra " + emp.getTarifa()
                + " euros la hora, le corresponde un sueldo de "
                + sueldoBruto + " euros.");
        
    }

    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        //Creo los 3 objetos Empleado pidiendo los datos al usuario
        Empleado emp1 = crearEmpleado(entrada, 1);
        Empleado emp2 = crearEmpleado(entrada, 2);
        Empleado emp3 = crearEmpleado(entrada, 3);
        
        //Calculo y muestro el sueldo bruto de cada uno 
        System.out.println("SUELDOS BRUTOS DE LOS EMPLEADOS");
        calcularYMostrarSueldo(emp1);
        calcularYMostrarSueldo(emp2);
        calcularYMostrarSueldo(emp3);
        
    }
    
}
