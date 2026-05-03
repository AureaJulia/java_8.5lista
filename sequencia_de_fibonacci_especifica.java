public class sequencia_de_fibonacci_especifica {
    public static void main(String[] args) {

            int a = 0; // primeiro termo
            int b = 1; // segundo termo
            int proximo;

            int somaTotal = 0;

            while (true) {
                proximo = a + b;

                // condição de parada
                if (proximo >= 50000) {
                    break;
                }

                // verifica se é ímpar e múltiplo de 3
                if (proximo % 2 != 0 && proximo % 3 == 0) {
                    somaTotal += proximo;
                }

                // atualiza os termos
                a = b;
                b = proximo;
            }

            System.out.println("Soma final dos termos válidos: " + somaTotal);
        }
    }
