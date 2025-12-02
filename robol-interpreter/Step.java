public class Step extends Statement {
    //saves amount of steps to be taken
    private Expression steps;

    //initializes steps
    public Step(Expression amount) {
        this.steps = amount;
    }
    
    //performs the step via the robots interface
    public void interpret(Robot robot) throws IllegalStepOutOfBoundsException{
        robot.doStep(this.steps);
    } 
}