import java.util.List;
import java.util.HashMap;

public class ProcDeclaration {
    Identifier name;
    ProcParameter parameters;
    List<Statement> procBody;

    public ProcDeclaration(Identifier id, ProcParameter params, List<Statement> body) {
        this.name = id;
        this.parameters = params;
        this.procBody = body;
    }

    //returns the mapping of parameters to be added to the activationRecord for the procedure
    public HashMap<String, Integer> mapParameters(ActualParameter actualParameters, Robot robot) {
        //fetch the lists of the parameters to map
        List<Identifier> formalParams = this.parameters.getParameters();
        List<Expression> actualParamsList = actualParameters.getParameters();

        HashMap<String, Integer> parameterValues = new HashMap<>();
        
        //map the formal parameters to the value of the actual parameters
        for (int i = 0; i < formalParams.size(); i++) {
            parameterValues.put(formalParams.get(i).getIdentifier(), Integer.valueOf(actualParamsList.get(i).getValue(robot)));
        }

        return parameterValues;
    }

    //runs the code in the body of the procedure
    public void call(Robot robot) throws IllegalStepOutOfBoundsException {
        for (Statement line : this.procBody) {
            line.interpret(robot);
        }
    }
}