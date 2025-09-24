import java.util.*;
public class distinctbitwiseor {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        HashSet<Integer> set= new  HashSet<>();
        for(int i=0;i<n;i++){
            int curror=0;
            for(int j=i;j<n;j++){
                curror|=arr[j];
                set.add(curror);
            }
        }
        System.out.println(set.size());
    

     }

}
