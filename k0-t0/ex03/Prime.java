public class Prime {
    public static void main(String[] args) {
        long number = 600851475143L;
        long largestPrimeFactor = getLargestPrimeFactor(number);
        System.out.println("O maior fator primo de " + number + " é: " + largestPrimeFactor);
    }

    public static long getLargestPrimeFactor(long n) {
        long largestFactor = 0;
        long divisor = 2;

        while (n > 1) {
            if (n % divisor == 0) {
                largestFactor = divisor;
                n /= divisor;
                while (n % divisor == 0) {
                    n /= divisor;
                }
            }
            divisor++;
            if (divisor * divisor > n && n > 1) {
                largestFactor = n;
                break;
            }
        }

        return largestFactor;
    }
}
