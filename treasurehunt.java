import java.util.Scanner;
public class treasurehunt {
      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
    
            // Read number of test cases
            int T = sc.nextInt();
            sc.nextLine(); // Consume newline
    
            while (T-- > 0) {
                String moves = sc.nextLine();
                int x = 0, y = 0;
    
                // Process movements
                for (char move : moves.toCharArray()) {
                    if (move == 'U') y++;   // Move Up
                    else if (move == 'D') y--;  // Move Down
                    else if (move == 'L') x--;  // Move Left
                    else if (move == 'R') x++;  // Move Right
                }
    
                // Print final position
                System.out.println(x + " " + y);
            }
    
            sc.close();
        }
    }
     

