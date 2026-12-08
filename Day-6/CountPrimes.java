import java.util.Arrays;

/**
 * Problem: Count Primes (LeetCode #204)
 * Given an integer n, return the number of prime numbers strictly less than n (< n).
 *
 * Sample Input:  n = 10  (primes: 2, 3, 5, 7) | n = 3 (prime: 2)
 * Sample Output: 4                            | 1
 */
public class CountPrimes {
    public static void main(String[] args) {
        int n = 3;
        int count = getCountPrimes(n);
        System.out.println("The number of prime numbers under < n is: "+count);
    }

    static int getCountPrimes(int n) {
        if (n <= 2) return 0; // Guard: prevents isPrime[0]/isPrime[1] out-of-bounds when n <= 1

        //Brute-Force -> O(n sqrt(n)) : O(1)
        // int count = 0;
        // for(int i=2; i<n; i++) {
        //     if(isPrime(i)) count++;
        // }
        // return count;

        // Optimal (Sieve of Eratosthenes) -> O(n log log n) time : O(n) space
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);
        isPrime[0] = false; // 0 and 1 are not prime
        isPrime[1] = false;

        // Cast (long) i * i to prevent int overflow when n is large
        for (int i = 2; (long) i * i < n; i++) {
            if (isPrime[i]) {
                // Start at i * i because smaller multiples (2*i, 3*i...) were already crossed off
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int count = 0;
        for (boolean prime : isPrime) {
            if (prime) count++;
        }
        return count;
    }

    // static boolean isPrime(int n) {
    //     for(int i=2; i*i<=n; i++) {
    //         if(n % i == 0) return false;
    //     }
    //     return true;
    // }
}
