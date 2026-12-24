package stack;

public class InfixToPostfix {
    public static int precedence(char operator) {
        switch (operator) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return 0;
        }
    }

    public static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    public static String convert(String infix) {
        CustomStack stack = new CustomStack(infix.length());
        String postfix = "";

        for (int i = 0; i < infix.length(); i++) {
            char current = infix.charAt(i);

            if (current == ' ') {
                continue;
            }

            if (Character.isLetterOrDigit(current)) {
                postfix += current;
            } else if (current == '(') {
                stack.push(current);
            } else if (current == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix += stack.pop();
                }
                if (stack.isEmpty()) {
                    return "Invalid expression!";
                }
                stack.pop();
            } else if (isOperator(current)) {
                while (!stack.isEmpty()
                        && stack.peek() != '('
                        && (precedence(stack.peek()) > precedence(current)
                        || (precedence(stack.peek()) == precedence(current) && current != '^'))) {
                    postfix += stack.pop();
                }
                stack.push(current);
            } else {
                return "Unknown character!";
            }
        }

        while (!stack.isEmpty()) {
            if (stack.peek() == '(') {
                return "Invalid expression!";
            }
            postfix += stack.pop();
        }

        return postfix;
    }
}
