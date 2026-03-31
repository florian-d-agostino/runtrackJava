import java.util.Scanner;


public class job02 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);


        System.out.print("Entrer votre nom : ");
        String nom = scanner.nextLine();
        System.out.print("Entrer votre prénom : ");
        String prenom = scanner.nextLine();

        System.out.println("Bonjour " + nom + " " + prenom +".");


        scanner.close();
        }
}
