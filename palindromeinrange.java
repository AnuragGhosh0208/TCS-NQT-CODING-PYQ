import java.util.*;
public class palindromeinrange {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int count=0;
        for(int i=m;i<=n;i++){
            if(isPalindrome(i)){
                count++;
            }
        }
        System.out.println(count);
    }
    public static boolean isPalindrome(int num){
        int original=num;
        int reverse=0;
        while(num>0){
            int rem=num%10;
            reverse= reverse*10 + rem;
            num/=10;
        }
        return reverse==original;
    }
}
