import java.util.Scanner;

public class job11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer un nombre : ");
        long factorielle = scanner.nextLong();
        long resultat =1;
        for (int i = 1; i <= factorielle; i++) {
            resultat *= i;
        }
        System.out.println("La factorielle est : " + resultat);
        scanner.close();
    }
}