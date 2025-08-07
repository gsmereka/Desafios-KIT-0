public class Fibonacci {
    public static void main(String[] args) {
        int maxValue = 4000000;
        int lastA = 0;
        int lastB = 1;
        int result = 0;
        int tempSum = 0;

        while (tempSum < maxValue) {
            if (tempSum % 2 == 0) {
                result += tempSum;
            }
            tempSum = lastA + lastB;
            lastA = lastB;
            lastB = tempSum;
        }

        System.out.println("O resultado da soma dos números pares de Fibonacci é: " + result);
    }
}