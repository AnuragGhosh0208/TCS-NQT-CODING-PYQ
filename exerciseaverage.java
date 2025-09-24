import java.util.*;
public class exerciseaverage{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int sum=0;
        
        for(int i=1;i<8;i++){
            
            System.out.print("day "+i +" exercise: ");
            int duration=sc.nextInt();
            sum+=duration;

        }
        double avg= sum/7;
        System.out.println("sum is "+sum);
        System.out.printf("%.1f",avg);
        sc.close();
    }
}