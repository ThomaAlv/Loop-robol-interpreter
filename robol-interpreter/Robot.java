import java.util.List;
import java.util.HashMap;
import java.util.Stack;

public class Robot {
    //private variables
    private Grid grid;
    private Position position;
    private Direction direction = new Direction();
    private Stack<ActivationRecord> runtimeStack = new Stack<>();
    private HashMap<String, ProcDeclaration> procDeclarations = new HashMap<>();
    private List<Statement> mainStatements;
    
    //initialize robot
    public Robot(Grid g, Position start, List<Statement> statements, List<Binding> bindings, List<ProcDeclaration> procs) {
        //assigns variables
        this.grid = g;
        this.position = start;
        printPosition();
        this.mainStatements = statements;

        //map bindings list to HashMap for ActivationRecord
        HashMap<String, Integer> mainBindings = new HashMap<>();
        if (bindings != null) {
            for (Binding binding : bindings) {
                mainBindings.put(binding.getIdentifier(), binding.getValue());
            }
        }

        //map ProcDeclaration list to HashMap
        if (procs != null) {
            for (ProcDeclaration proc : procs) {
                procDeclarations.put(proc.name.getIdentifier(), proc);
            }
        }

        //can put null as parentScope since we assume the program will be without illegal variable access requests
        ActivationRecord main = new ActivationRecord(null, mainBindings);
        runtimeStack.push(main);
    }

    //interprets and runs all statements in the program
    public void runProgram() throws IllegalStepOutOfBoundsException {
        for (Statement statement : this.mainStatements) {
            statement.interpret(this);
        }
        //pops main from the runtime stack
        runtimeStack.pop();
    }

    //returns the value of a variable; checks runtimeStack's current local scope first, then global scope
    public int getIdentifierValue(String identifier) {
        return runtimeStack.peek().getIdentifierValue(identifier);
    }

    //fetches the robot's current position as a string for printing 
    public String getPosition() {
        return String.format("(%d, %d)", this.position.getX(), this.position.getY());
    }
    //prints the robot's current position
    public void printPosition() {
        this.position.printPos();
    }

    //calls a declared procedure from the registry
    public void doCall(String identifier, ActualParameter paramValues) throws IllegalStepOutOfBoundsException {
        //maps the procedure to be called's parameters and adds corresponding ActivationRecord to the runtimeStack
        this.runtimeStack.push(
            new ActivationRecord(
                //set static link to main
                this.runtimeStack.lastElement(),
                this.procDeclarations.get(identifier).mapParameters(paramValues, this)
            )
        );
        //calls the procedure to run
        this.procDeclarations.get(identifier).call(this);
        
        //pops the procedure from the runtime stack
        this.runtimeStack.pop();
    }

    //changes the robot's current orientation
    public void doTurn(Orientation newDirection) {
        this.direction.changeDirection(newDirection);
    }

    //executes a step in the direction robot is currently facing and executes position check
    public void doStep(Expression amount) throws IllegalStepOutOfBoundsException {
        //get value of expression with self as designated robot
        int amnt = amount.getValue(this);

        //makes the step
        switch (this.direction.getDirection()) {
            case 1: //east
                System.out.println(String.format(
                    "Stepping %d steps east!", amnt
                ));
                this.position.stepX(amnt);
                break;
            case 2: //south
                System.out.println(String.format(
                    "Stepping %d steps south!", amnt
                ));
                this.position.stepY(amnt*(-1));
                break;
            case 3: //west
                System.out.println(String.format(
                    "Stepping %d steps west!", amnt
                ));
                this.position.stepX(amnt*(-1));
                break;
            default: //north - default only when north due to exhaustion
                System.out.println(String.format(
                    "Stepping %d steps north!", amnt
                ));
                this.position.stepY(amnt);
                break;
        }
        printPosition();
        checkPosition();
    }
    //checks the robot's current position on grid; throws exception if illegal position
    private void checkPosition() throws IllegalStepOutOfBoundsException{
        this.grid.checkPos(position.getX(), position.getY());
    }

    //sets a value for an identifier in the bindings
    private void assignVariable(String identifier, int value) {
        this.runtimeStack.peek().assignVariable(identifier, value);
    }

    //calls the assignVariable-function to update the bindings
    public void doAssignment(String identifier, String operator) {
        if (operator.equals("--")) {
            //decrement value of variable if operator is --
            assignVariable(identifier, getIdentifierValue(identifier) - 1);
        } else {
            //increment value of variable if operator is ++
            assignVariable(identifier, getIdentifierValue(identifier) + 1);
        }
    }
}