import java.util.*;
public class sumofcubes {
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int s =sc.nextInt();
        int e=sc.nextInt();
        int sum=0;
        for(int i=s;i<=e;i++){
            sum+=(i*i*i);
        }
        System.out.println(sum);

    }
}
