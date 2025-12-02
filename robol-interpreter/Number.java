public class Number extends Expression {
    private int number;

    //sets the inner number
    public Number(int num) {
        this.number = num;
    }

    //fetch the value of the number
    public int getValue(Robot robot) {
        return this.number;
    }
}