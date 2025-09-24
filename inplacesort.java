import java.util.Scanner;

public class inplacesort {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read input line
        String line = sc.nextLine();
        String[] tokens = line.split(" ");
        int[] nums = new int[tokens.length];

        // Convert input to integer array
        for (int i = 0; i < tokens.length; i++) {
            nums[i] = Integer.parseInt(tokens[i]);
        }
        int arr[]=new int[nums.length];
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==3){
                arr[k]=nums[i];
                k++;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==6){
                arr[k]=nums[i];
                k++;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==7){
                arr[k]=nums[i];
                k++;
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");

        }
    }
}

