import java.util.Scanner;

public class job08 {
    public static void main(String[] args) {
        int somme = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer un nombre : ");
        int nombre = scanner.nextInt();

        for (int i = 1; i <= nombre; i++){
        somme += (i * i * i);
        }
        System.out.println("La somme des cubes des nombres de 1 à " + nombre + " est : " + somme);
    scanner.close();
}}
