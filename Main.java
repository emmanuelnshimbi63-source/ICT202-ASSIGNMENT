
import java.util.Stack;

public class Main {

    // check priority
    static int p(char c) {
        if (c == '+' || c == '-') return 1;
        if (c == '*' || c == '/') return 2;
        return 0;
    }

    // infix to postfix
    static String postfix(String exp) {
        Stack<Character> s = new Stack<>();
        String result = "";

        for (char c : exp.toCharArray()) {

            if (Character.isLetterOrDigit(c)) {
                result += c;
            }

            else if (c == '(') {
                s.push(c);
            }

            else if (c == ')') {
                while (s.peek() != '(')
                    result += s.pop();
                s.pop();
            }

            else { // operator
                while (!s.isEmpty() && p(s.peek()) >= p(c))
                    result += s.pop();
                s.push(c);
            }
        }

        while (!s.isEmpty())
            result += s.pop();

        return result;
    }

    public static void main(String[] args) {
        String infix = "(A+B)*C";

        System.out.println("Postfix: " + postfix(infix));
    }
}
