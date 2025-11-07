import java.util.Scanner;

public class classManager {
    public static void main (String[] args){


        Scanner scanner = new Scanner(System.in);
        System.out.print("entrer le nombre des étudiants: ");
        int N = scanner.nextInt();
        System.out.print("entrer le nombre des bancs: ");
        int M = scanner.nextInt();

        int student = 1;

        int totalPlaces = M * 2;
        if (N > totalPlaces) {
            System.out.println("Pas assez de places! " + (N - totalPlaces) + " étudiant(s) ne trouveront pas de place.");
        }



        for (int i = 1; i <= M; i++) {
            System.out.println("Banc "+i);
            if (student <= N) {
                System.out.print("Étudiant " + student);

            }
        }
        scanner.close();
    }

}
