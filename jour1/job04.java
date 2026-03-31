import java.util.Scanner;

public class job04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Veuillez entrer un nombre : ");
        int nombre = scanner.nextInt();
        int carre = nombre * nombre;
        System.out.println("Le carré de " + nombre + " est : "  + carre );

        scanner.close();




    }
}
