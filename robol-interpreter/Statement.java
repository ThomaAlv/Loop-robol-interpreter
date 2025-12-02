//determines a statement
abstract class Statement implements Interpretable {
   public abstract void interpret(Robot robot) throws IllegalStepOutOfBoundsException;
}