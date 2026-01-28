import java.util.Scanner;

public class Acumulador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ninos = 0, ninas = 0;
        int adolescentesH = 0, adolescentesM = 0;
        int adultosJovenesH = 0, adultosJovenesM = 0;
        int adultosH = 0, adultosM = 0;
        int terceraEdadH = 0, terceraEdadM = 0;
        String salir = "N";

        while (!salir.equalsIgnoreCase("S")) {
            System.out.println("Ingresa tu género (H/M): ");
            String genero = sc.next();
            System.out.println("Ingrese tu edad: ");
            int edad = sc.nextInt();

            if (edad >= 1 && edad <= 15) {
                if (genero.equalsIgnoreCase("H")) {
                    ninos++;
                } else if (genero.equalsIgnoreCase("M")) {
                    ninas++;
                }
            } 
            else if (edad >= 16 && edad <= 20) {
                if (genero.equalsIgnoreCase("H")) {
                    adolescentesH++;
                } else if (genero.equalsIgnoreCase("M")) {
                    adolescentesM++;
                }
            } 
            else if (edad >= 21 && edad <= 30) {
                if (genero.equalsIgnoreCase("H")) {
                    adultosJovenesH++;
                } else if (genero.equalsIgnoreCase("M")) {
                    adultosJovenesM++;
                }
            } 
            else if (edad >= 31 && edad <= 60) {
                if (genero.equalsIgnoreCase("H")) {
                    adultosH++;
                } else if (genero.equalsIgnoreCase("M")) {
                    adultosM++;
                }
            } 
            else if (edad > 60) {
                if (genero.equalsIgnoreCase("H")) {
                    terceraEdadH++;
                } else if (genero.equalsIgnoreCase("M")) {
                    terceraEdadM++;
                }
            }

            System.out.print("¿Desea salir? (S para salir / cualquier otra letra para continuar): ");
            salir = sc.next();
        }

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Niños (1-15): " + ninos);
        System.out.println("Niñas (1-15): " + ninas);

        System.out.println("Adolescentes Hombres (16-20): " + adolescentesH);
        System.out.println("Adolescentes Mujeres (16-20): " + adolescentesM);

        System.out.println("Adultos Jóvenes Hombres (21-30): " + adultosJovenesH);
        System.out.println("Adultos Jóvenes Mujeres (21-30): " + adultosJovenesM);

        System.out.println("Adultos Hombres (31-60): " + adultosH);
        System.out.println("Adultos Mujeres (31-60): " + adultosM);

        System.out.println("Tercera Edad Hombres (60+): " + terceraEdadH);
        System.out.println("Tercera Edad Mujeres (60+): " + terceraEdadM);
    }
}