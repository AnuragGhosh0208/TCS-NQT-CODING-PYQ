import java.util.*;
public class secondqs {
    public static void main(String[] args) {   
    Scanner sc= new Scanner(System.in);
    String line=sc.nextLine();
    String [] tokens=line.split(" ");
    ArrayList<Integer> list= new ArrayList<>();
    for(int i =0;i<tokens.length;i++){
        list.add(Integer.parseInt(tokens[i]));
    }
    int sum=0;
    int l =list.get(list.size()-1);
    int first=list.get(0);
    int n=l-first+1;
    
    
        sum=(n*(first+l))/2;
    
    System.out.println(sum);
    }   
}