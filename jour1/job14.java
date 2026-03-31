import java.util.Scanner;


public class job14 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez un nombre : ");
        int nombre = scanner.nextInt();
        String s = String.valueOf(nombre);
        for (int i = s.length() - 1; i >= 0; i--){
            System.out.print(s.charAt(i));
        }
        scanner.close();

    }
    
}
