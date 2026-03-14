
package javaapplication1;

public class Functions {
    public static boolean checkFormatDate (String date) {
        if (date.length() != 9) {   // Si la longitud es distinta a 9, no hemos puesto bien la fecha
            return false;
        }
        String[] parts = date.split("/");  //Establecemos el split en la "/"
        
                String d = parts[0]; // Guardamos el dia
                String m = parts[1]; // mes
                String y = parts[2]; // año
                
        if (!isNumeric(d) || !isNumeric(m) || !isNumeric(y)) { //Comprobamos que sean todos los campos numeros. 
        return false;
    }
            int day = Integer.parseInt(d); //Convertimos los valores a int para comprobar luego que no se pasen. 
            int month = Integer.parseInt(m); 
            
        if (day > 31 || month > 12){ //Ningún mes tiene 32 días, ni hay 13 meses. 
        return false; 
    }
        else return true; //Si cumple todos los requisitos, está bien. 
    }
    public static int calculateAge(String birthDate) {
        String actual = "19/02/2026";       //Establecemos la fecha actual. 
        
        if (!checkFormatDate(birthDate)) { //Si la fecha no es válida, devolvemos -1. Esto señaliza que da error.
            return -1;
        }
        
        String[] partsActual = actual.split("/"); //Separamos los dias, meses, y el año de la fecha actual.
        int d1 = Integer.parseInt(partsActual[0]);  //Ya que estamos, los casteamos a Int. 
        int m1 = Integer.parseInt(partsActual[1]);
        int y1 = Integer.parseInt(partsActual[2]);
        
        String[] parts = birthDate.split("/"); //Ahora, separamos los de la fecha de nacimiento. 
        int d2 = Integer.parseInt(parts[0]);   //Para sorpresa de nadie, los casteamos también. 
        int m2 = Integer.parseInt(parts[1]);
        int y2 = Integer.parseInt(parts[2]);

        int age = y1 - y2; //Calculo para determinar los años, así de primeras. 

        if (m1 < m2 || m1 == m2 && d1 < d2) { //Esto determina si dentro del año en el que estamos ha cumplido años ya o no. Si cumple la condición, no los ha cumplido. 
            age--;
        }

        return age; //Devolvemos el número correspondiente. 
    }
    public static boolean isNumeric (String str) {
        
        for (int i = 0; i < str.length(); i++) {  //Este bucle repasa todo el string. 
            if (!Character.isDigit(str.charAt(i))) { //Como encuentre un solo caracter del string que no sea digito, me enfado. 
                return false; 
            }
        }
        return true; //Si todos los caracteres del string son numeros, es que es numerico, ¿no?
    }
    public static boolean isAlphabetic (String str) {
        
        for (int i = 0; i < str.length(); i++) {  //Repaso todo el string
            if (!Character.isLetter(str.charAt(i))) { //Si no es letra, damos false.
                return false; 
            }
        }
        return true; //Si todos los caracteres del string son letras, es alfabetico. 
    }
}
