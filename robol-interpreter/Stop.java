public class Stop extends Statement {
    public void interpret(Robot robot) { //prints the final position of the robot on program end
        System.out.println(String.format(
            "Robot has stopped at position: %s", robot.getPosition()
        ));
    }
}