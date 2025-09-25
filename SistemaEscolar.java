
import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];

        // Entrada das 8 notas
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a nota do " + (i+1) + "º Bimestre: ");
            notas[i] = sc.nextDouble();
        }

        // Exibir notas bimestrais
        System.out.println("\n=== MÉDIAS BIMESTRAIS ===");
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("%dº Bimestre: %.1f%n", (i+1), notas[i]);
        }

        // Médias semestrais
        double media1Semestre = (notas[0] + notas[1] + notas[2] + notas[3]) / 4;
        double media2Semestre = (notas[4] + notas[5] + notas[6] + notas[7]) / 4;

        System.out.println("\n=== MÉDIAS SEMESTRAIS ===");
        System.out.printf("1º Semestre: %.1f%n", media1Semestre);
        System.out.printf("2º Semestre: %.1f%n", media2Semestre);

        // Média final
        double mediaFinal = (media1Semestre + media2Semestre) / 2;

        System.out.println("\n=== MÉDIA FINAL ===");
        System.out.printf("Média Final: %.1f%n", mediaFinal);

        sc.close();
    }
}
