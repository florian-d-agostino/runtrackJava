import java.util.Scanner;

public class job13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer un nombre entre 1 et 9 : ");
        int nombre = scanner.nextInt();
        int resultat = 1;
        if (nombre <= 9) {
            for (int i = 1; i <= 10; i++) {
                resultat = nombre * i;
                System.out.println("La table de multiplication de " + i + "x" + nombre + " est : " + resultat);

            }
        } else {
            System.out.println("Le nombre doit être compris entre 1 et 9");
        }

        scanner.close();

    }
}
