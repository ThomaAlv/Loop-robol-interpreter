public class Call extends Statement {
    private Identifier name;
    private ActualParameter paramValues;

    public Call(Identifier id, ActualParameter params) {
        this.name = id;
        this.paramValues = params;
    }

    public void interpret(Robot robot) throws IllegalStepOutOfBoundsException {
        robot.doCall(this.name.getIdentifier(), this.paramValues);
    }  
}