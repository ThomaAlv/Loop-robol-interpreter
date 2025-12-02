import java.util.List;

public class Loop extends Statement {
    ArithmeticExpression cond;
    List<Statement> statements;

    public Loop(ArithmeticExpression exp, List<Statement> stmt) {
        this.cond = exp;
        this.statements = stmt;
    }

    public void interpret(Robot robot) throws IllegalStepOutOfBoundsException {
        while (this.cond.getValue(robot) == 1) {
            for (Statement statement : this.statements) {
                statement.interpret(robot);
            }
        }
    }
    
}