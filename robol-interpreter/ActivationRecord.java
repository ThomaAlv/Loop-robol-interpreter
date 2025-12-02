import java.util.HashMap;

public class ActivationRecord {
    ActivationRecord staticLink;
    //localVariables includes parameters
    HashMap<String, Integer> localVariables;

    public ActivationRecord(ActivationRecord parentScope, HashMap<String, Integer> vars) {
        this.staticLink = parentScope;
        this.localVariables = vars;
    }

    //returns the variable's value if it occurs in localVariables, else follows static link
    //and returns variable from the global scope
    public int getIdentifierValue(String identifier) {
        if (hasVariable(identifier)) {
            return this.localVariables.get(identifier);
        } else return this.staticLink.getIdentifierValue(identifier);
    }

    public void assignVariable(String identifier, int value) {
        this.localVariables.put(identifier, value);
    }

    //checks if the given variable is bound in this scope
    private Boolean hasVariable(String identifier) {
        return localVariables.containsKey(identifier);
    }
}