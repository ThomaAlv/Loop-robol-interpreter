public class ArithmeticExpression extends Expression {
    private BinaryOperator operator;
    private Expression exp1, exp2;

    //initialises the arithmetic expression
    public ArithmeticExpression(BinaryOperator op, Expression ex1, Expression ex2) {
        this.operator = op;
        this.exp1 = ex1;
        this.exp2 = ex2;
    }
    
    //returns the value of the expression - needs robot for varaible declarations
    public int getValue(Robot robot) {
        int value1 = exp1.getValue(robot);
        int value2 = exp2.getValue(robot);

        switch (this.operator.getOperator()) {
            case PLUS:
                return value1 + value2;
            case MINUS:
                return value1 - value2;
            case MULTIPLY:
                return value1 * value2;
            case EQUAL:
                if (value1 == value2) {
                    return 1;
                } else return 0;
            case LARGER:
                if (value1 > value2) {
                    return 1;
                } else return 0;
            //implicitly a case SMALLER:
            default:
                if (value1 < value2) {
                    return 1;
                } else return 0;
        }
    }
}