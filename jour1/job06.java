import java.util.Scanner;

public class job06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer un nombre : ");
        int nombre1 = scanner.nextInt();
        System.out.print("Entrer un nombre : ");
        int nombre2 = scanner.nextInt();
        System.out.print("Entrer un nombre : ");
        int nombre3 = scanner.nextInt();
        System.out.print("Entrer un nombre : ");
        int nombre4 = scanner.nextInt();
        System.out.print("Entrer un nombre : ");
        int nombre5 = scanner.nextInt();
        
        int somme = nombre1 + nombre2 + nombre3 + nombre4 + nombre5;
        int moyenne = somme / 5;
        System.out.println("La moyenne des nombres est : " + moyenne);
        scanner.close();
    }
}
