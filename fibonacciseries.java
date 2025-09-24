import java.util.Scanner;

public class fibonacciseries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a=0,b=1;
        int next=0;
        System.out.print(a+" "+b+" ");
        for(int i=2;i<=n;i++){
            next=a+b;
            System.out.print(next+ " ");
         
            a=b;
            b=next;;
        }
    }
}
