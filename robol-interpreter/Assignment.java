public class Assignment extends Statement {
    Identifier iden;
    String oper;

    public Assignment(Identifier id, String operator) {
        this.iden = id;
        this.oper = operator;
    }

    public void interpret(Robot robot) throws IllegalStepOutOfBoundsException {
        robot.doAssignment(this.iden.getIdentifier(), this.oper);
    }
}