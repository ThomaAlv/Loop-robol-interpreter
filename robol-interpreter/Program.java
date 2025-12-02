public class Program {
    private Robot robot;
    
    public Program(Robot robot) {
        this.robot = robot;
    }

    //runs the statements inside the robot
    public void interpret() throws IllegalStepOutOfBoundsException {
        robot.runProgram();
    }
}