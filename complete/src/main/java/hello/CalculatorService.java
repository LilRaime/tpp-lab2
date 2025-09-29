package hello;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class CalculatorService {
    public double calculate(String expr) {
        Expression expression = new ExpressionBuilder(expr).build();
        return expression.evaluate();
    }
}
