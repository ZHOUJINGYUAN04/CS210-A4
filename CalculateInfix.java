public class CalculateInfix {

    public static Double infixToPostfix(QueueADT<Object> tokens) {

        QueueADT<Object> output = new Queue<>();
        StackADT<Character> operators = new Stack<>();

        while (!tokens.isEmpty()) {

            Object token = tokens.remove();

            if (token instanceof Double) {
                output.add(token);
            }

            else if (token instanceof Character) {

                char currentOp = (Character) token;

                if (currentOp == '(') {
                    operators.push(currentOp);
                }

                else if (currentOp == ')') {

                    while (!operators.isEmpty() && operators.peek() != '(') {
                        output.add(operators.pop());
                    }

                    if (operators.isEmpty())
                        throw new IllegalArgumentException("Mismatched parentheses");

                    operators.pop(); 
                }

                else { 

                    while (!operators.isEmpty() &&
                          ((precedence(operators.peek()) > precedence(currentOp)) ||
                          (precedence(operators.peek()) == precedence(currentOp)
                                  && currentOp != '^'))) {

                        output.add(operators.pop());
                    }

                    operators.push(currentOp);
                }
            }
        }

        while (!operators.isEmpty()) {

            char top = operators.pop();

            if (top == '(' || top == ')')
                throw new IllegalArgumentException("Mismatched parentheses");

            output.add(top);
        }

        return CalculatePostfix.postfixToResult(output);
    }

    private static int precedence(char op) {

        switch (op) {
            case '^': return 3;
            case '*':
            case '/': return 2;
            case '+':
            case '-': return 1;
            default: return 0;
        }
    }
}