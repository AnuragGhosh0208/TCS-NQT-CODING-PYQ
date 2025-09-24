import java.util.*;
public class diffbwminandmax {
    public static void main(String[] args) {
        
    
    Scanner sc= new Scanner(System.in);
    String line= sc.nextLine();
    String[] tokens=line.split(" ");
    int arr[]= new int[tokens.length];
    for(int i =0;i<tokens.length;i++){
        arr[i]=Integer.parseInt(tokens[i]);
    }
    int minval=arr[0];
    int maxdif=Integer.MIN_VALUE;
    for(int i =1;i<arr.length;i++){
        int diff=arr[i]-minval;
        if(diff>maxdif){
            maxdif=diff;

        }
        if(arr[i]<minval){
            minval=arr[i];
        }
    }
    System.out.println(maxdif);

}

}
