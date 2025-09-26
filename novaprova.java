import java.util.Scanner; // Importa o Scanner para ler a entrada do usuário

public class novaprova { // ATENÇÃO: A classe deve ter o nome EXATO: Novaprova

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

// 1. Coleta as 8 notas do ano
        System.out.println("--- Entrada de Notas ---");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Digite a %dª nota anual: ", i + 1);
            notas[i] = scanner.nextDouble();
        }

// 2. Cálculos das Médias Bimestrais
        double mediaBimestre1 = (notas[0] + notas[1]) / 2.0;
        double mediaBimestre2 = (notas[2] + notas[3]) / 2.0;
        double mediaBimestre3 = (notas[4] + notas[5]) / 2.0;
        double mediaBimestre4 = (notas[6] + notas[7]) / 2.0;

// 3. Cálculos das Médias Semestrais
        double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2.0;
        double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2.0;

// 4. Cálculo da Média Final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2.0;

// 5. Apresentação dos resultados (Formato claro e informativo)
        System.out.println("\n--- Resultados do Sistema Escolar ---");

        System.out.printf("1º Bimestre: %.1f%n", mediaBimestre1);
        System.out.printf("2º Bimestre: %.1f%n", mediaBimestre2);
        System.out.printf("1º Semestre: %.1f%n", mediaSemestre1);

        System.out.println("-------------------------------------");

        System.out.printf("3º Bimestre: %.1f%n", mediaBimestre3);
        System.out.printf("4º Bimestre: %.1f%n", mediaBimestre4);
        System.out.printf("2º Semestre: %.1f%n", mediaSemestre2);

        System.out.println("-------------------------------------");

        System.out.printf("Média Final: %.1f%n", mediaFinal);

        System.out.println("-------------------------------------");

// Fecha o scanner
        scanner.close();
    }
}
