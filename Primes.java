public class Primes {
    public static void main(String[] args) {
        final int N = Integer.parseInt(args[0]);
        boolean[] isPrime = new boolean[N + 1];
        int countPrime = N - 1; 

        
        for (int i = 2; i <= N; i++) {
            isPrime[i] = true;
        }

        for (int p = 2; p <= Math.sqrt(N); p++) {
            if (isPrime[p]) {  
                int multiple = 2 * p;
                while (multiple <= N) {
                    if (isPrime[multiple]) { 
                        isPrime[multiple] = false;
                        countPrime--;
                    }
                    multiple = multiple + p;
                }
            }
        }

        System.out.println("Prime numbers up to " + N + ":");
        for (int i = 2; i <= N; i++) {
            if (isPrime[i]) {
                System.out.println(i);
            }
        }

        int percentage = (countPrime * 100) / (N);
        System.out.println("There are " + countPrime + " primes between 2 and " + N + " (" + percentage + "% are primes)");
    }
}