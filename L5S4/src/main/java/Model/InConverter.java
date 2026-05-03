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
        // Убираем все пробельные символы
        String expr = inStr.replaceAll("\\s+", "");

        // Проверяем на неизвестные символы
        String available = "1234567890+-*/()^";
        for (int i = 0; i < expr.length(); i++) {
            if (available.indexOf(expr.charAt(i)) == -1) {
                throw new RuntimeException("Выражение содержит неизвестный символ: " + expr.charAt(i));
            }
        }

        stack = new Stack<>();
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < expr.length()) {
            char ch = expr.charAt(i);

            // Если цифра – собираем число полностью
            if (Character.isDigit(ch)) {
                StringBuilder num = new StringBuilder();
                while (i < expr.length() && Character.isDigit(expr.charAt(i))) {
                    num.append(expr.charAt(i));
                    i++;
                }
                out.append(num).append(" ");
                continue; // i уже указывает на следующий символ после числа
            }

            // Обработка скобок и операторов
            if (ch == '(') {
                stack.push(new Operators("("));
                i++;
            } else if (ch == ')') {
                while (!stack.isEmpty() && !stack.peek().getValue().equals("(")) {
                    out.append(stack.pop().getValue()).append(" ");
                }
                if (stack.isEmpty()) {
                    throw new RuntimeException("Несогласованные скобки: лишняя закрывающая скобка");
                }
                stack.pop(); // удаляем '('
                i++;
            } else { // оператор
                String op;
                // Определяем, унарный ли + или -
                if ((ch == '+' || ch == '-') &&
                        (i == 0 || expr.charAt(i-1) == '(' || Operators.isOperatorChar(expr.charAt(i-1)))) {
                    op = "u" + ch;
                } else if (ch == '^') {
                    op = "^";
                } else {
                    op = String.valueOf(ch);
                }

                Operators currOp = new Operators(op);

                // Обработка стека с учётом ассоциативности
                if (op.equals("^") || op.equals("u+") || op.equals("u-")) {
                    // Правоассоциативные: выталкиваем только операторы с БОЛЬШИМ приоритетом
                    while (!stack.isEmpty() && !stack.peek().getValue().equals("(") &&
                            stack.peek().getPriority() > currOp.getPriority()) {
                        out.append(stack.pop().getValue()).append(" ");
                    }
                } else {
                    // Левоассоциативные: выталкиваем операторы с БОЛЬШИМ ИЛИ РАВНЫМ приоритетом
                    while (!stack.isEmpty() && !stack.peek().getValue().equals("(") &&
                            stack.peek().getPriority() >= currOp.getPriority()) {
                        out.append(stack.pop().getValue()).append(" ");
                    }
                }
                stack.push(currOp);
                i++;
            }
        }

        // Выталкиваем оставшиеся операторы из стека
        while (!stack.isEmpty()) {
            Operators op = stack.pop();
            if (op.getValue().equals("(") || op.getValue().equals(")")) {
                throw new RuntimeException("Несогласованные скобки в выражении");
            }
            out.append(op.getValue()).append(" ");
        }

        // Убираем последний пробел, если есть
        OutStr = out.toString().trim();
    }
}