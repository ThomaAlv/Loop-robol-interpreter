public class Direction {
    /* INTEGER-BASED DIRECTION: 
     * 1 = EAST
     * 2 = SOUTH
     * 3 = WEST
     * 4 = NORTH
     */
    //initialize direction to east
    private int direction = 1;

    //changes direction with edge-case handling
    public void changeDirection(Orientation newDir) {
        if (newDir.equals(Orientation.CLOCKWISE)) {
            if (this.direction == 4) {
                this.direction = 1;
            } else this.direction++;
        } else {
            if (this.direction == 1) {
                this.direction = 4;
            } else this.direction--;
        }
    }

    public int getDirection() {
        return this.direction;
    }
}