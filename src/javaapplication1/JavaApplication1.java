package javaapplication1;

import java.util.Scanner;
        
public class JavaApplication1 {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        char[][] Cuadricula = new char [6][6];
        char[][] Cuadricula_invisible = new char [6][6];
        char[] ABCD = {' ', 'A', 'B', 'C', 'D', 'E'};
        char acierto = '*';
        char fallo = 'X';
        int vida = 4;
        int barcos = 0;
        
        // tablero
                
        for (int i = 0; i < Cuadricula.length; i++) {
            for (int j = 0; j < Cuadricula.length; j++) {
                Cuadricula[i][j] = '~';
                Cuadricula_invisible[i][j] = '~';
            }
        }
        
        // posición
        while (barcos < 4) {
            int x = (int)(Math.random()*6);
            int y = (int)(Math.random()*6);
            if (Cuadricula_invisible[x][y] == '~'){
                Cuadricula_invisible[x][y] = '*';
                barcos++;
            }
            
        }
        
        while (vida > 0) {
            
         // que te lo muestre
        System.out.println(ABCD);
        for (int i = 1; i < Cuadricula.length; i++) {
            System.out.print(i + "");
              for (int j = 1
                      ; j < Cuadricula.length; j++) {
                System.out.print(Cuadricula[i][j] + " ");
            }
            System.out.println(" ");
        }
            
        System.out.println("Inserta la fila y la columna separadas por espacio: ");
            int x = sc.nextInt();
            int y = sc.nextInt();
        
           if (Cuadricula_invisible[x][y] == '*') {
             Cuadricula[x][y] = acierto;
             vida--;
            } else {
             Cuadricula[x][y] = fallo;
            }
            }
        
        System.out.println("Has ganado!");
        System.out.println("This is version 2.0, cloned from GitHub");
    }
}
