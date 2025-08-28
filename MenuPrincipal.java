package REPASO;
import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args ){

        //declaración de objetos
        Scanner sc = new Scanner(System.in);
        Array a = new Array();
        Matrices m = new Matrices();

        //declaración de variables
        int cantidad = 0, opcion = 0, continuar = 0;
        boolean bandera = true;


        System.out.println("ingrese la dimensión: ");
        cantidad = sc.nextInt();
        int[] array= new int[cantidad]; 
        int [][] matrizEnteros = new int[cantidad][cantidad];
        Matrices[][] matrizObjetual = new Matrices[cantidad][cantidad];
        
        System.out.println("Opcióna a ejecutar: 1) Llenar array | 2) Llenar matriz | 3) Llenar matriz objetual");
        opcion = sc.nextInt();

        while (bandera) {
            switch (opcion) {
                case 1:
                    array = a.LlenarArray(cantidad);
                    a.mostrarArray(array);
                    break;
                case 2:
                    matrizEnteros = m.llenarMatrizEnteros(cantidad);
                    m.mostrarMatrizEntero(matrizEnteros);
                    break;
                case 3:
                    matrizObjetual = m.LlenarMatrizObjetual(cantidad);
                    m.mostrarMatrizObjetual(matrizObjetual);
                    break;
                default:
                    System.out.println("La opción no es válida" );
                    break;
            }
            System.out.println("\n Desea continuar con la ejecución: 1) 'SI' 2) 'NO'");
            continuar = sc.nextInt();

            if (continuar >1 ) {
                bandera = false;
            }
        }
    }
}
