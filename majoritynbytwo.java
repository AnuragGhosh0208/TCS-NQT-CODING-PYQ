import java.util.*;
import java.util.Scanner;

public class majoritynbytwo {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    
    System.out.println(majority(arr));
    sc.close();
    }
    public static List<Integer> majority(int []arr){
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer> map= new HashMap<>();
        int n= arr.length;
        for(int i =0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int x:map.keySet()){
            if(map.get(x)>=n/2){
                list.add(x);
            }
        }
        return list;
    }


}
