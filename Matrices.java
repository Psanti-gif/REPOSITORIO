package REPASO;
import java.util.Scanner;

public class Matrices {

    String producto;
    int cantidadproducto;
    double precio;
    Scanner sc = new Scanner(System.in);

    public Matrices(){
        producto = "";
        cantidadproducto = 0;
        precio = 0;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

  

    public int getCantidadproducto() {
        return cantidadproducto;
    }

    public void setCantidadproducto(int cantidadproducto) {
        this.cantidadproducto = cantidadproducto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int[][] llenarMatrizEnteros(int cantidad) {
        int[][] matriz = new int[cantidad][cantidad];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                matriz[i][j] = (int) (Math.random() * 500 + 1);
            }
        }

        return matriz;

    }
    public void mostrarMatrizEntero(int[][] matriz){
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(" ");
        }
    }

    public Matrices[][] LlenarMatrizObjetual(int cantidad){
        Matrices[][] matrizObjetual = new Matrices[cantidad][cantidad]; //con esta instrucción se declara la matriz
        for (int i = 0; i < cantidad; i++) {
            for (int j = 0; j < cantidad; j++) {
                Matrices m = new Matrices(); //Con esta se declara un objeto de tipo matrices.
                System.out.println("Ingrese el producto: ");
                m.setProducto(sc.next());
                System.out.println("Ingrese la cantidad de producto: ");
                m.setCantidadproducto(sc.nextInt());
                System.out.println("Ingrese el precio: ");
                m.setPrecio(sc.nextInt());
                matrizObjetual[i][j] = m;
            }
        }

        return matrizObjetual;
    }
    public void mostrarMatrizObjetual(Matrices[][] matrizObjetual){

        for (int i = 0; i < matrizObjetual.length; i++) {
            for (int j = 0; j < matrizObjetual.length; j++) {
                System.out.print("--" + matrizObjetual[i][j].getProducto());
                System.out.print("--" + matrizObjetual[i][j].getCantidadproducto());
                System.out.println("--" + matrizObjetual[i][j].getPrecio());
            }
            System.out.println(" ");
        }
    }
  
}
