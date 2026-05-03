import java.util.Scanner;

public class simulador_de_crescimento_populacional {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            double populacaoA = 50000;
            double populacaoB = 150000;

            System.out.print("Digite a taxa de crescimento anual da cidade A (%): ");
            double taxaA = sc.nextDouble();

            double taxaB = 1.5; // fixa
            int anos = 0;

            while (populacaoA < populacaoB) {

                // crescimento anual
                populacaoA += populacaoA * (taxaA / 100.0);
                populacaoB += populacaoB * (taxaB / 100.0);

                anos++;

                double diferenca = Math.abs(populacaoA - populacaoB);

                if (diferenca < 10000 || anos % 5 == 0) {
                    System.out.println("Atenção: Cidades se aproximando em tamanho!");
                }

                System.out.printf("Ano %d -> A: %.0f | B: %.0f%n",
                        anos, populacaoA, populacaoB);
            }

            System.out.println("\nCidade A igualou ou superou Cidade B após " + anos + " anos.");

            sc.close();
        }
    }
