import java.util.*;
public class sumofmultiples {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++){
            sum=sum+ i*n;

        }
        System.out.println(sum);
    }
}
