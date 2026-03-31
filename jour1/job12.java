import java.util.Scanner;

public class job12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer un nombre : ");
        int nombre = scanner.nextInt();
        if (nombre > 0) {
            for (int i = 0; i < nombre; i++) {
                if (i % 2 == 0) {
                    System.out.println("Les nombres pair de 0 à " + nombre + " sont : " + i);
                }
            }
        } else {
            System.out.println("Le nombre doit être positif");
        }

        scanner.close();

    }
}
