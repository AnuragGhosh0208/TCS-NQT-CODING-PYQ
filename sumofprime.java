import java.util.*;
public class sumofprime {
static boolean isprime(int num){
    if(num==1){
        return false;
    }
    if(num==2){
        return true;
    }
    for(int i =2;i*i<=num;i++){
        if(num%i==0){
            return false;
        }
        
    }
    return true;

    
}
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int s=0;
    for(int i =2;i<=n;i++){
        if(isprime(i)){
            s+=i;
        }
    }
    System.out.println(s);
   } 
}
