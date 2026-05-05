package Model;

import java.util.Stack;

import java.util.Set;

public class OutConverter {

    private static final Set<String> VALID_OPERATORS = Set.of("+", "-", "*", "/", "^", "u+", "u-");

    /**
     * Вычисляет значение выражения, записанного в ПОЛИЗ.
     * @param polizExpr строка в обратной польской нотации (элементы разделены пробелами)
     * @return результат вычисления
     */
    public static double evaluate(String polizExpr) {
        Stack<Double> stack = new Stack<>();
        String[] tokens = polizExpr.split("\\s+");

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            // Пробуем интерпретировать как число
            try {
                double num = Double.parseDouble(token);
                stack.push(num);
                continue;
            } catch (NumberFormatException ignored) {
                // не число – проверяем, оператор ли это
            }

            // Проверка: является ли токен допустимым оператором
            if (!VALID_OPERATORS.contains(token)) {
                throw new RuntimeException("Неизвестный оператор: " + token);
            }

            // Обработка унарных операторов
            if (token.equals("u+") || token.equals("u-")) {
                if (stack.isEmpty())
                    throw new RuntimeException("Недостаточно операндов для унарного оператора " + token);
                double a = stack.pop();
                double res = Operators.apply(token, a);
                stack.push(res);
            } else {
                // Бинарный оператор
                if (stack.size() < 2)
                    throw new RuntimeException("Недостаточно операндов для оператора " + token);
                double b = stack.pop();
                double a = stack.pop();
                double res = Operators.apply(token, a, b);
                stack.push(res);
            }
        }

        if (stack.size() != 1) {
            throw new RuntimeException("Некорректное выражение ПОЛИЗ: осталось более одного значения в стеке");
        }
        return stack.pop();
    }

    // Для удобства тестирования можно добавить main, но не обязательно
    public static void main(String[] args) {
        InConverter conv = new InConverter("1*(5+1)");
        System.out.println("ПОЛИЗ: " + conv.getOutStr());
        double result = OutConverter.evaluate(conv.getOutStr());
        System.out.println("Результат: " + result);
    }
}