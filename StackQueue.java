
import java.util.*;

public class StackQueue {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        
        int T = input.nextInt();
        input.nextLine();

        
        for (int t = 0; t < T; t++) {

            String line = input.nextLine();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            
            for (int i = 0; i < line.length(); i++) {

                char ch = line.charAt(i);

                
                if (Character.isLetter(ch)) {

                    stack.push(ch);
                }

            
                else if (ch == '*') {

                    
                    if (!stack.isEmpty()) {

                    
                        char removed = stack.pop();

                        queue.offer(removed);
                    }
                }
            }

         
            System.out.print("[ ");

            
            for (int i = stack.size() - 1; i >= 0; i--) {

                System.out.print(stack.get(i) + " ");
            }

            System.out.print("] ");

            System.out.print("[ ");

            
            for (char ch : queue) {

                System.out.print(ch + " ");
            }

            System.out.println("]");
        }

        input.close();
    }
}
