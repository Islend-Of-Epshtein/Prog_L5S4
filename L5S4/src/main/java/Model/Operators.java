package Model;

import static java.lang.Double.NaN;

public class Operators implements Comparable {
    private String value;
    private int priority = 0;

    @Override
    public int compareTo(Object o) {
        if (o instanceof String str) {
            // Можно доработать при необходимости
        }
        return 0;
    }

    // Универсальный метод для выполнения операции (бинарной или унарной)
    public static double apply(String op, double... args) {
        if (args.length == 1) {
            return switch (op) {
                case "u+" -> +args[0];
                case "u-" -> -args[0];
                default -> NaN;
            };
        } else if (args.length == 2) {
            double a = args[0];
            double b = args[1];
            return switch (op) {
                case "+" -> a + b;
                case "-" -> a - b;
                case "*" -> a * b;
                case "/" -> a / b;
                case "^", "**" -> Math.pow(a, b);
                default -> NaN;
            };
        }
        return NaN;
    }

    private void setPriority() {
        switch (value) {
            case "(" -> priority = 0;
            case ")" -> priority = 1;
            case "+", "-" -> priority = 2;
            case "*", "/" -> priority = 3;
            case "^", "**" -> priority = 4;
            case "u+", "u-" -> priority = 5;
            default -> priority = -1;
        }
    }

    public Operators(String str) {
        this.value = str;
        setPriority();
    }

    public int getPriority() {
        return priority;
    }

    public String getValue() {
        return value;
    }

    public static boolean isOperand(char a) {
        return switch (a) {
            case '+', '-', '*', '/', '^' -> true;
            default -> false;
        };
    }

    // Проверка, является ли символ оператором (включая скобки для внутреннего использования)
    public static boolean isOperatorChar(char c) {
        return isOperand(c) || c == '(' || c == ')';
    }
}