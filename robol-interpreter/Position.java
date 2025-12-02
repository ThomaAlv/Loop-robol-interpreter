public class Position {
    private int x, y;

    public Position(Start startPos) {
        this.x = startPos.x.getValue(null);
        this.y = startPos.y.getValue(null);
    }

    //interface for changing position
    public void stepX(int amnt) {
        this.x += amnt;
    }
    public void stepY(int amnt) {
        this.y += amnt;
    }

    //prints the current position
    public void printPos() {
        System.out.println(String.format(
            "Robot is at position: (%d, %d).\n", getX(), getY()
        ));
    }
   
    //interface for fetching position
    public int getX() {
        return this.x;
    }
    public int getY() {
        return this.y;
    }
}