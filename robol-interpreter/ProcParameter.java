import java.util.List;

public class ProcParameter {
    private List<Identifier> parameters;

    public ProcParameter(List<Identifier> params) {
        this.parameters = params;
    }

    public List<Identifier> getParameters() {
        return this.parameters;
    }
}