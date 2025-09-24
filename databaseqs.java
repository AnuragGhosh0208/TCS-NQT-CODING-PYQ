import java.util.*;
public class databaseqs {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n =sc.nextInt();
        String finalnames="";
        int asciisum=0;
        int femalecount=0;
        for(int i=0;i<n;i++){
            String name= sc.next();
            int age= sc.nextInt();
            char grade=sc.next().charAt(0);
            String gender=sc.next();
            if(age>20){
                finalnames+= name+" ";
                
            }
            if(gender.equals("Female")){
                asciisum+=grade;
                femalecount++;
            }
        }
        System.out.println(finalnames.trim());
        int avg=0;
        if(femalecount>0){
             avg=asciisum/femalecount;
        }
        System.out.println(avg);
    }
}
