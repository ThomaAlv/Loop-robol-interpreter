import java.util.List;

public class ActualParameter {
    List<Expression> parameters;

    public ActualParameter(List<Expression> params) {
        this.parameters = params;
    }

    public List<Expression> getParameters() {
        return this.parameters;
    }
}