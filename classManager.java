import java.util.Scanner;

public class classManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le nombre d'étudiants (N) : ");
        int N = scanner.nextInt();

        System.out.print("Entrez le nombre de bancs (M) : ");
        int M = scanner.nextInt();

        int placesDisponibles = M * 2;

        if (N > placesDisponibles) {
            System.out.println("Attention ! Il n’y a pas assez de places pour tous les étudiants !");
            System.out.println("Seulement " + placesDisponibles + " places disponibles pour " + N + " étudiants.");
        }

        int etudiant = 1;
        for (int i = 1; i <= M; i++) {
            System.out.print("Banc " + i + " : ");

            if (etudiant <= N) {
                System.out.print("Étudiant " + etudiant);
                etudiant++;
            }

            if (etudiant <= N) {
                System.out.print(", Étudiant " + etudiant);
                etudiant++;
            }

            System.out.println();
        }

        if (etudiant <= N) {
            System.out.print("Les étudiants suivants n’ont pas trouvé de place : ");
            for (int i = etudiant; i <= N; i++) {
                System.out.print("Étudiant " + i);
                if (i < N) System.out.print(", ");
            }
            System.out.println();
        }

        scanner.close();
    }
}
