public class Binding {
    private Identifier identifier;
    private Number value;

    public Binding(Identifier id, Number val) {
        this.identifier = id;
        this.value = val;
    }

    public String getIdentifier() {
        return this.identifier.getIdentifier();
    }

    public int getValue() {
        return this.value.getValue(null);
    }
}