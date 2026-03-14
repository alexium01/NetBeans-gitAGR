
package javaapplication1;

public class NewClass {
    public static void main(String[] args) {
    int array [][] = new int [3][3];
    int suma = 0;
    
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                array [i][j] = 9;
                suma += array[i][j];
                System.out.print(suma + " ");
            }
        }
        for (int i = 0; i < array.length; i++) {
            System.out.println(" ");
            for (int j = 0; j < array.length; j++) {
                System.out.print(" " + array[i][j] + " ");
            }  
    }System.out.println(" ");
        System.out.println("suma = " + suma);
  }
}
