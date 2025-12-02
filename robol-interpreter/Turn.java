public class Turn extends Statement {
    Orientation turnDirection;

    public Turn (Orientation newDir) {
        this.turnDirection = newDir;
    }

    //calls the robot's turn-function
    public void interpret(Robot robot) {
        robot.doTurn(this.turnDirection);
    }
    
}