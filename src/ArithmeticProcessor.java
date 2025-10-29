public class ArithmeticProcessor {

    private static int Precedence(String operator) {
        return switch (operator) {
            case "+", "-" -> 1;
            case "*", "/" -> 2;
            case "^" -> 3;
            default -> 0;
        };
    }

    public static String Process(String expression){
        if (expression.isEmpty() || expression.matches("\\s+"))
            throw new ArithmeticException("Empty expression");
        StringBuilder result = new StringBuilder();
        ArrayStack<String> stack = new ArrayStack<>();
        StringBuilder numToken = new StringBuilder();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (Character.isDigit(c) || c == '.')
                numToken.append(c);
            else
                if (!numToken.isEmpty()) {
                    result.append(numToken).append(" ");
                    numToken.delete(0, numToken.length());
                }
                if (c == ' ')
                    continue;
                switch(c) {
                    case '(':
                        stack.push(String.valueOf(c));
                        break;
                    case ')':
                        while (!stack.peek().equals("("))
                            result.append(stack.pop()).append(" ");
                        stack.pop();
                        break;
                    case '^':
                        while(!stack.isEmpty() && Precedence(stack.peek())>3)
                            result.append(stack.pop()).append(" ");
                        stack.push(String.valueOf(c));
                        break;
                    case '*':
                    case '/':
                        while(!stack.isEmpty() && Precedence(stack.peek())>=2)
                            result.append(stack.pop()).append(" ");;
                        stack.push(String.valueOf(c));
                        break;
                    case '+':
                    case '-':
                        while(!stack.isEmpty() && Precedence(stack.peek())>=1)
                            result.append(stack.pop()).append(" ");
                        stack.push(String.valueOf(c));
                        break;
                }
            }
        if (!numToken.isEmpty())
            result.append(numToken).append(' ');
        while (!stack.isEmpty())
            result.append(stack.pop()).append(" ");
        return result.toString().trim();
        }
    public static Double Evaluate(String expression) {
        String postfix = Process(expression);
        String[] tokens = postfix.split(" ");
        ArrayStack<String> nums = new ArrayStack<>();
        double a;
        double b;

        for (String token: tokens) {
            if (token.matches("(\\d*\\.)?\\d+"))
                nums.push(token);
            else {
                b = Double.parseDouble(nums.pop());
                a = Double.parseDouble(nums.pop());
                switch (token) {
                    case "^":
                        nums.push(String.valueOf(Math.pow(a, b)));
                        break;
                    case "*":
                        nums.push(String.valueOf(a * b));
                        break;
                    case "/":
                        nums.push(String.valueOf(a/b));
                        break;
                    case "+":
                        nums.push(String.valueOf(a+b));
                        break;
                    case "-":
                        nums.push(String.valueOf(a-b));
                        break;
                }
            }
        }
        return Double.parseDouble(nums.pop());
    }

    public static void main(String[] args) {
        System.out.println(Evaluate("(10*2)+2"));

    }


}
