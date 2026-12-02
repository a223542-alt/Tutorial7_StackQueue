
import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class PalindromePhrase {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            int T = Integer.parseInt(input.nextLine().trim());

            for (int t = 0; t < T; t++) {

                String phrase = input.nextLine();

                Stack<Character> stack = new Stack<>();
                Queue<Character> queue = new LinkedList<>();

                
                for (int i = 0; i < phrase.length(); i++) {

                    char ch = phrase.charAt(i);

                   
                    if (Character.isLetterOrDigit(ch)) {

                        ch = Character.toLowerCase(ch);

                       
                        stack.push(ch);
                        queue.offer(ch);
                    }
                }

                
                boolean isPalindrome = true;

                while (!stack.isEmpty()) {

                    char stackChar = stack.pop();
                    char queueChar = queue.poll();

                    if (stackChar != queueChar) {

                        isPalindrome = false;
                        break;
                    }
                }

                
                if (isPalindrome) {

                    System.out.println("Yes");

                } else {

                    System.out.println("No");
                }
            }
        }
    }
}
