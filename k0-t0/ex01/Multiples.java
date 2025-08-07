public class Multiples {
    public static void main(String[] args) {
        int maxLimit = 1000;
        int sum = 0;

        for (int i = 0; i < maxLimit; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                sum += i;
            }
        }

        System.out.println("Resultado da soma de múltiplos de 3 ou 5 abaixo de 1000 é: " + sum);
    }

    }
