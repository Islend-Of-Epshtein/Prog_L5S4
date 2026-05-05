package Model;

import java.util.Stack;

public class InConverter {
    private Stack<Operators> stack;
    private final String inStr;
    private String OutStr;

    public InConverter(String InStr) {
        this.inStr = InStr;
        Convert();
    }

    public String getInStr() {
        return inStr;
    }

    public String getOutStr() {
        return OutStr;
    }

    private void Convert() {
        String expr = inStr.replaceAll("\\s+", "");

        String available = "1234567890+-*/()^";
        for (int i = 0; i < expr.length(); i++) {
            if (available.indexOf(expr.charAt(i)) == -1) {
                throw new RuntimeException("Выражение содержит неизвестный символ: " + expr.charAt(i));
            }
        }

        // Проверка на пустые скобки
        if (expr.contains("()")) {
            throw new RuntimeException("Выражение содержит пустые скобки");
        }

        stack = new Stack<>();
        StringBuilder out = new StringBuilder();
        boolean lastWasOperand = false; // флаг: последний токен был числом или ')'

        int i = 0;
        while (i < expr.length()) {
            char ch = expr.charAt(i);

            if (Character.isDigit(ch)) {
                // Проверка: два числа подряд без оператора
                if (lastWasOperand) {
                    throw new RuntimeException("Пропущен оператор между операндами");
                }
                StringBuilder num = new StringBuilder();
                while (i < expr.length() && Character.isDigit(expr.charAt(i))) {
                    num.append(expr.charAt(i));
                    i++;
                }
                out.append(num).append(" ");
                lastWasOperand = true;
                continue;
            }

            if (ch == '(') {
                // Проверка: перед '(' должно быть пусто или оператор, но не число
                if (lastWasOperand) {
                    throw new RuntimeException("Пропущен оператор между операндами");
                }
                stack.push(new Operators("("));
                lastWasOperand = false;
                i++;
            } else if (ch == ')') {
                // Проверка: перед ')' должно быть число или ')'
                if (!lastWasOperand) {
                    throw new RuntimeException("Пропущен операнд перед скобкой");
                }
                while (!stack.isEmpty() && !stack.peek().getValue().equals("(")) {
                    out.append(stack.pop().getValue()).append(" ");
                }
                if (stack.isEmpty()) {
                    throw new RuntimeException("Несогласованные скобки: лишняя закрывающая скобка");
                }
                stack.pop();
                // lastWasOperand остаётся true, так как ')' ведёт себя как операнд
                i++;
            } else { // оператор
                String op;
                boolean isUnary = (ch == '+' || ch == '-')
                        && (i == 0 || expr.charAt(i - 1) == '('
                        || (Operators.isOperatorChar(expr.charAt(i - 1))
                        && expr.charAt(i - 1) != ')'));

                if (isUnary) {
                    op = "u" + ch;
                } else {
                    op = String.valueOf(ch);
                }

                // Проверка: два бинарных оператора подряд
                if (!isUnary && !lastWasOperand && i != 0 && expr.charAt(i - 1) != ')') {
                    throw new RuntimeException("Пропущен операнд для оператора " + op);
                }

                Operators currOp = new Operators(op);

                if (op.equals("^") || op.equals("u+") || op.equals("u-")) {
                    while (!stack.isEmpty() && !stack.peek().getValue().equals("(")
                            && stack.peek().getPriority() > currOp.getPriority()) {
                        out.append(stack.pop().getValue()).append(" ");
                    }
                } else {
                    while (!stack.isEmpty() && !stack.peek().getValue().equals("(")
                            && stack.peek().getPriority() >= currOp.getPriority()) {
                        out.append(stack.pop().getValue()).append(" ");
                    }
                }
                stack.push(currOp);
                if (!isUnary) {
                    lastWasOperand = false;
                }
                i++;
            }
        }

        // Проверка: выражение не может заканчиваться бинарным оператором
        if (!lastWasOperand && !expr.endsWith(")")) {
            throw new RuntimeException("Пропущен операнд в конце выражения");
        }

        while (!stack.isEmpty()) {
            Operators op = stack.pop();
            if (op.getValue().equals("(") || op.getValue().equals(")")) {
                throw new RuntimeException("Несогласованные скобки в выражении");
            }
            out.append(op.getValue()).append(" ");
        }

        OutStr = out.toString().trim();
    }
}