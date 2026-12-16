
import java.util.Scanner;

public class moglix_test {

    public static int longestValidParentheses(String s) {

        int openCount = 0;
        int closeCount = 0;
        int maxLength = 0;

    
        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                openCount++;
            } else {
                closeCount++;
            }

            if (openCount == closeCount) {
                maxLength = Math.max(maxLength, 2 * closeCount);
            } 
            else if (closeCount > openCount) {
                openCount = 0;
                closeCount = 0;
            }
        }

        openCount = 0;
        closeCount = 0;

        
        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) == '(') {
                openCount++;
            } else {
                closeCount++;
            }

            if (openCount == closeCount) {
                maxLength = Math.max(maxLength, 2 * openCount);
            } 
            else if (openCount > closeCount) {
                openCount = 0;
                closeCount = 0;
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int result = longestValidParentheses(s);

        System.out.println("Longest valid parentheses length is: " + result);

        sc.close();
    }
}
