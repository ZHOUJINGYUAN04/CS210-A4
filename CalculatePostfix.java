public class CalculatePostfix {

    public static Double postfixToResult(QueueADT<Object> tokens) {

        StackADT<Double> stack = new Stack<>();

        while (!tokens.isEmpty()) {

            Object token = tokens.remove();

            if (token instanceof Double) {
                stack.push((Double) token);

            } else if (token instanceof Character) {

                if (stack.isEmpty())
                    throw new IllegalArgumentException("Malformed expression");

                double b = stack.pop();

                if (stack.isEmpty())
                    throw new IllegalArgumentException("Malformed expression");

                double a = stack.pop();

                char op = (Character) token;
                double result;

                switch (op) {
    case '+':
        result = a + b;
        break;

    case '-':
        result = a - b;
        break;

    case '*':
        result = a * b;
        break;

    case '^':
        result = Math.pow(a, b);
        break;   // 🔥 YOU NEED THIS

    case '/':
        if (b == 0)
            throw new IllegalArgumentException("Division by zero");
        result = a / b;
        break;

    default:
        throw new IllegalArgumentException("Unknown operator");
}

                stack.push(result);
            }
        }

        if (stack.isEmpty())
            throw new IllegalArgumentException("Malformed expression");

        double result = stack.pop();

        if (!stack.isEmpty())
            throw new IllegalArgumentException("Too many operands");

        return result;
    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.err.println("Usage: java CalculatePostfix \"expr\"");
            return;
        }

        QueueADT<Object> tokens = Tokenizer.readTokens(args[0]);
        Double result = postfixToResult(tokens);
        System.out.println("Answer: " + result);
    }
}