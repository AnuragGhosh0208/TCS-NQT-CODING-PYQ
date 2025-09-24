import java.util.*;
public class mostsellingitem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int itemcost=0;
        double totalprice=0;
        int max=0;
        String finalitem="";
        for(int i =0;i<n;i++){
            String item=sc.next();
            int quantity=sc.nextInt();
            int price=sc.nextInt();
             itemcost=quantity*price;
            totalprice+=itemcost;
            if(itemcost>max){
                max=itemcost;
                finalitem=item;
            }
        }
        double avg=totalprice/n;
        System.out.println(finalitem +" ,"+ itemcost +"," + String.format("%.2f",avg));
    }

    
}
