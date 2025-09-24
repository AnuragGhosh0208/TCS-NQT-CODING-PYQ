import java.util.*;
public class frequencyofword {
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String input=sc.nextLine();
        String [] words=input.split(" ");
        Map<String,Integer> map=new LinkedHashMap<>();
        for(String word:words){
            map.put(word, map.getOrDefault(word,0)+1);
        }
        for(Map.Entry<String, Integer> entry:map.entrySet()){
            System.out.print(entry.getKey()+ " "+ entry.getValue()+ " ");
        }
}
}
