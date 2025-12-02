public class Grid {
    private int x, y;

    //assign the grid to the inner variables
    public Grid(Number xAxis, Number yAxis) {
        this.x = xAxis.getValue(null);
        this.y = yAxis.getValue(null);
    }

    public void initialize() {

    }

    //checks given position and throws exception if illegal step out of the grid's bounds occurs
    public void checkPos(int xPos, int yPos) throws IllegalStepOutOfBoundsException {
        if (xPos > this.x || xPos < 0 || yPos > this.y || yPos < 0) {
            throw new IllegalStepOutOfBoundsException(
                String.format("Robot fell out of the world! \nPosition (%d, %d) out of bounds for grid (%d, %d)!", xPos, yPos, this.x, this.y)
            );
        }
    }
}