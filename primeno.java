import java.util.Scanner;
public class primeno {
    


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read input number
        int num = sc.nextInt();

        // Check if prime and print result
        if (isPrime(num)) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }

        sc.close();
    }

    public static boolean isPrime(int num) {
        if (num <= 1) return false; // 0 and 1 are not prime
        if (num == 2) return true;  // 2 is the only even prime number
        if (num % 2 == 0) return false; // Even numbers > 2 are not prime
        
        // Check odd numbers from 3 to √n (without using sqrt())
        for(int i=3;i*i<=num;i+=2){
            if(num%i==0){
                return false;
            }
        }
        
        return true; // No divisors found, it's prime
    }
}


