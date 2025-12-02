//determines what is an interpretable instruction
public interface Interpretable {
    void interpret(Robot robot) throws IllegalStepOutOfBoundsException;
}