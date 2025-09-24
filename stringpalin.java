import java.util.*;
public class stringpalin {
    public static void main(String[] args) {
        
    
    Scanner sc= new Scanner(System.in);
    String input=sc.nextLine();
    String rev= new StringBuilder(input).reverse().toString();
    if(input.equals(rev)){
        System.out.println("true");
    }else{
        System.out.println("false");
    }
}
}