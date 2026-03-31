import java.util.Scanner;

class job05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Veuillez entrer un premier nombre : ");
        int nombre1 = scanner.nextInt();

        System.out.print("Veuillez entrer un second nombre : ");
        int nombre2 = scanner.nextInt();

        System.out.println("Veuillez entrer un troisième nombre : ");
        int nombre3 = scanner.nextInt();

        if (nombre1 >= nombre2 && nombre1 >= nombre3) {
            System.out.println("Le plus grand nombre est : " + nombre1);
        } else if (nombre2 >= nombre1 && nombre2 >= nombre3) {
            System.out.println("Le plus grand nombre est : " + nombre2);
        } else {
            System.out.println("Le plus grand nombre est : " + nombre3);
        }
        scanner.close();
    }
}