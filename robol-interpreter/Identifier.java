public class Identifier extends Expression {
    private String identifier;

    public Identifier(String iden) {
        this.identifier = iden;
    }

    //return the identifier's string value
    public int getValue(Robot robot) {
        return robot.getIdentifierValue(identifier);
    }

    public String getIdentifier() {
        return this.identifier; 
    }
}