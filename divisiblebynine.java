import java.util.*;
public class divisiblebynine {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int num=sc.nextInt();
        int temp =num;
        int sum=0;
        while(temp>0){
            sum= sum +temp%10;
            temp=temp/10;
        }
        if(sum%9==0){
            System.out.println(num+" is divisible by 9");
        }
        else{
            System.out.println(num+ " is not divisible by 9");
        }
    }
}
