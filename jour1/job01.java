import java.util.Scanner;


public class job01 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer une chaîne de carctère : ");

        String chaine = scanner.nextLine();

        System.out.println("Vous avez entrer : " + chaine);

        scanner.close();
    }
}
